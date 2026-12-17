import { useEffect, useState } from 'react'
import { merr, ndrysho, shto } from '../perbashket/api'
import { POZITAT } from '../perbashket/formatimi'
import { useSesioni } from '../perbashket/Sesioni'

export default function BashkohuTerminit({ termini, pasNdryshimit }) {
  const { perdoruesi } = useSesioni()
  const [pozita, setPozita] = useState(perdoruesi.pozita)
  const [imja, setImja] = useState(null)
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    merr('/pjesemarrjet/te-miat')
      .then((lista) => setImja(lista.find((p) => p.termini.id === termini.id)))
      .catch((e) => setGabimi(e.message))
  }, [termini])

  async function vepro(veprimi) {
    try {
      await veprimi()
      setGabimi('')
      pasNdryshimit()
    } catch (e) {
      setGabimi(e.message)
    }
  }

  const bashkohu = () => vepro(() => shto('/pjesemarrjet', { terminiId: termini.id, pozita }))
  const largohu = () => vepro(() => ndrysho(`/pjesemarrjet/${imja.id}/largohu`))

  const aktiv = termini.gjendja === 'HAPUR' || termini.gjendja === 'PLOT'
  const neTermin = imja?.gjendja === 'PRANUAR' || imja?.gjendja === 'NE_PRITJE'

  return (
    <div className="bashkohu">
      {imja?.gjendja === 'PRANUAR' && (
        <p>Je pranuar në këtë termin. Telefoni i organizatorit: <strong>{imja.telefoniOrganizatorit}</strong></p>
      )}
      {imja?.gjendja === 'NE_PRITJE' && <p>Kërkesa jote është në pritje.</p>}
      {imja?.gjendja === 'REFUZUAR' && <p>Organizatori e ka refuzuar kërkesën tënde.</p>}

      {neTermin && aktiv && (
        <button className="butoni" onClick={largohu}>
          {imja.gjendja === 'PRANUAR' ? 'Largohu nga termini' : 'Tërhiqe kërkesën'}
        </button>
      )}

      {!neTermin && imja?.gjendja !== 'REFUZUAR' && termini.gjendja === 'HAPUR' && (
        <>
          <label>Pozita
            <select value={pozita} onChange={(e) => setPozita(e.target.value)}>
              {Object.entries(POZITAT).map(([vlera, emri]) => (
                <option key={vlera} value={vlera}>{emri}</option>
              ))}
            </select>
          </label>
          <button className="butoni kryesor" onClick={bashkohu}>
            {termini.menyraPranimit === 'AUTOMATIK' ? 'Bashkohu' : 'Dërgo kërkesën'}
          </button>
        </>
      )}
      {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
    </div>
  )
}
