import { useCallback, useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import { merr, ndrysho } from '../perbashket/api'
import { GJENDJA_TERMINIT, emriIDites, euro, mungojne, ora } from '../perbashket/formatimi'
import { useSesioni } from '../perbashket/Sesioni'
import BashkohuTerminit from '../pjesemarrja/BashkohuTerminit'
import ListaLojtareve from '../pjesemarrja/ListaLojtareve'
import FushaGrafike from './FushaGrafike'

export default function DetajetTerminit() {
  const { id } = useParams()
  const { perdoruesi } = useSesioni()
  const [termini, setTermini] = useState(null)
  const [pjesemarrjet, setPjesemarrjet] = useState([])
  const [gabimi, setGabimi] = useState('')

  const ngarko = useCallback(async () => {
    try {
      setTermini(await merr(`/terminet/${id}`))
      setPjesemarrjet(await merr(`/pjesemarrjet/termini/${id}`))
    } catch (e) {
      setGabimi(e.message)
    }
  }, [id])

  useEffect(() => {
    ngarko()
  }, [ngarko])

  async function anulo() {
    try {
      await ndrysho(`/terminet/${id}/anulo`)
      ngarko()
    } catch (e) {
      setGabimi(e.message)
    }
  }

  if (!termini) {
    return <main className="faqja">{gabimi && <p className="gabimi">{gabimi}</p>}</main>
  }

  const organizator = termini.organizatoriId === perdoruesi.id
  const aktiv = termini.gjendja === 'HAPUR' || termini.gjendja === 'PLOT'

  return (
    <main className="faqja">
      <h1>{termini.fusha}</h1>
      <p className="nentitulli">{termini.qyteti}, {termini.adresa}</p>

      <div className="detajet">
        <div>
          <FushaGrafike kapaciteti={termini.kapaciteti} vendeTeLira={termini.vendeTeLira} />
          {termini.shenimi && <p className="shenimi">{termini.shenimi}</p>}
        </div>

        <aside>
          <p className="detajet-ora">{ora(termini.fillimi)}</p>
          <p className="detajet-data">{emriIDites(termini.fillimi)}</p>
          <dl>
            <dt>Vende</dt>
            <dd>{aktiv ? mungojne(termini.vendeTeLira) : GJENDJA_TERMINIT[termini.gjendja]}</dd>
            <dt>Formati</dt>
            <dd>{termini.formati}</dd>
            <dt>Çmimi</dt>
            <dd>{euro(termini.cmimiPerLojtar)} për lojtar</dd>
            <dt>Organizatori</dt>
            <dd>{organizator ? 'Ti' : termini.organizatori}</dd>
          </dl>

          {organizator && aktiv && (
            <button className="butoni" onClick={anulo}>Anulo terminin</button>
          )}
          {!organizator && <BashkohuTerminit termini={termini} pasNdryshimit={ngarko} />}
          {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
        </aside>
      </div>

      <ListaLojtareve termini={termini} pjesemarrjet={pjesemarrjet}
                      organizator={organizator && aktiv}
                      shenoMungesat={organizator && termini.gjendja === 'PERFUNDUAR'}
                      pasNdryshimit={ngarko} />
    </main>
  )
}
