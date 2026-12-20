import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { merr, shto } from '../perbashket/api'
import { dataIso, euro, oraEPlote, shtoDite } from '../perbashket/formatimi'
import FushaGrafike from './FushaGrafike'

const KAPACITETI = { '5v5': 10, '6v6': 12, '7v7': 14 }

export default function KrijoTermin() {
  const navigo = useNavigate()
  const [fushat, setFushat] = useState([])
  const [oraret, setOraret] = useState([])
  const [gabimi, setGabimi] = useState('')
  const [fushaId, setFushaId] = useState('')
  const [data, setData] = useState(dataIso(shtoDite(new Date(), 1)))
  const [ora, setOra] = useState(null)
  const [formati, setFormati] = useState('5v5')
  const [mungojne, setMungojne] = useState(1)
  const [menyraPranimit, setMenyraPranimit] = useState('ME_MIRATIM')
  const [shenimi, setShenimi] = useState('')

  const fusha = fushat.find((f) => f.id === Number(fushaId))
  const kapaciteti = KAPACITETI[formati]

  useEffect(() => {
    merr('/fushat').then(setFushat).catch((e) => setGabimi(e.message))
  }, [])

  useEffect(() => {
    setOra(null)
    setOraret([])
    if (fushaId && data) {
      merr(`/fushat/${fushaId}/oraret?data=${data}`).then(setOraret).catch((e) => setGabimi(e.message))
    }
  }, [fushaId, data])

  async function krijo(ngjarja) {
    ngjarja.preventDefault()
    if (ora === null) {
      setGabimi('Zgjidhe një orë të lirë.')
      return
    }
    try {
      const termini = await shto('/terminet', {
        fushaId: Number(fushaId),
        fillimi: `${data}T${oraEPlote(ora)}:00`,
        formati,
        lojtareTeSiguruar: kapaciteti - mungojne,
        menyraPranimit,
        shenimi,
      })
      navigo(`/terminet/${termini.id}`)
    } catch (e) {
      setGabimi(e.message)
    }
  }

  return (
    <main className="faqja">
      <h1>Krijo termin</h1>
      <div className="krijo">
        <form className="forma" onSubmit={krijo}>
          <label>Fusha
            <select value={fushaId} onChange={(e) => setFushaId(e.target.value)} required>
              <option value="">Zgjidhe fushën</option>
              {fushat.map((f) => (
                <option key={f.id} value={f.id}>{f.qyteti}: {f.emri} ({euro(f.cmimiOre)}/orë)</option>
              ))}
            </select>
          </label>

          <label>Data
            <input type="date" value={data} required
                   min={dataIso(new Date())} max={dataIso(shtoDite(new Date(), 29))}
                   onChange={(e) => setData(e.target.value)} />
          </label>

          <fieldset>
            <legend>Ora</legend>
            {!fushaId && <p className="ndihme">Zgjidhe fushën për t'i parë oraret e lira.</p>}
            <div className="oraret">
              {oraret.map((o) => (
                <button key={o.ora} type="button" disabled={!o.iLire} aria-pressed={ora === o.ora}
                        className={ora === o.ora ? 'ora zgjedhur' : 'ora'}
                        onClick={() => setOra(o.ora)}>
                  {oraEPlote(o.ora)}
                </button>
              ))}
            </div>
          </fieldset>

          <div className="dy-kolona">
            <label>Formati
              <select value={formati} onChange={(e) => setFormati(e.target.value)}>
                {Object.keys(KAPACITETI).map((f) => <option key={f}>{f}</option>)}
              </select>
            </label>
            <label>Sa lojtarë të mungojnë?
              <input type="number" min="1" max={kapaciteti - 1} value={mungojne} required
                     onChange={(e) => setMungojne(Number(e.target.value))} />
            </label>
          </div>

          <fieldset>
            <legend>Si pranohen lojtarët?</legend>
            <label className="zgjedhje">
              <input type="radio" name="menyra" checked={menyraPranimit === 'ME_MIRATIM'}
                     onChange={() => setMenyraPranimit('ME_MIRATIM')} />
              Unë vendos për secilën kërkesë
            </label>
            <label className="zgjedhje">
              <input type="radio" name="menyra" checked={menyraPranimit === 'AUTOMATIK'}
                     onChange={() => setMenyraPranimit('AUTOMATIK')} />
              Kush vjen i pari, pranohet menjëherë
            </label>
          </fieldset>

          <label>Shënim (opsional)
            <textarea rows="2" maxLength="200" value={shenimi} onChange={(e) => setShenimi(e.target.value)} />
          </label>

          {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
          <button className="butoni kryesor">Krijo termin</button>
        </form>

        <aside>
          <FushaGrafike kapaciteti={kapaciteti}
                        vendeTeLira={Math.min(Math.max(mungojne, 0), kapaciteti - 1)} />
          {fusha && <p>Çmimi për lojtar: <strong>{euro(fusha.cmimiOre / kapaciteti)}</strong></p>}
        </aside>
      </div>
    </main>
  )
}
