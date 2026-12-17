import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { merr } from '../perbashket/api'
import { dataIso, emriIDites } from '../perbashket/formatimi'
import RreshtiTerminit from './RreshtiTerminit'

export default function ListaTermineve() {
  const [terminet, setTerminet] = useState(null)
  const [fushat, setFushat] = useState([])
  const [filtri, setFiltri] = useState({ qyteti: '', data: '', formati: '' })
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    merr('/fushat').then(setFushat).catch((e) => setGabimi(e.message))
  }, [])

  useEffect(() => {
    merr('/terminet?' + new URLSearchParams(filtri))
      .then(setTerminet)
      .catch((e) => setGabimi(e.message))
  }, [filtri])

  const qytetet = [...new Set(fushat.map((f) => f.qyteti))]
  const ndrysho = (e) => setFiltri({ ...filtri, [e.target.name]: e.target.value })

  return (
    <main className="faqja">
      <h1>Kush po kërkon lojtarë?</h1>

      <div className="filtri">
        <label>Qyteti
          <select name="qyteti" value={filtri.qyteti} onChange={ndrysho}>
            <option value="">Të gjitha</option>
            {qytetet.map((q) => <option key={q}>{q}</option>)}
          </select>
        </label>
        <label>Data
          <input type="date" name="data" min={dataIso(new Date())} value={filtri.data} onChange={ndrysho} />
        </label>
        <label>Formati
          <select name="formati" value={filtri.formati} onChange={ndrysho}>
            <option value="">Të gjitha</option>
            <option>5v5</option>
            <option>6v6</option>
            <option>7v7</option>
          </select>
        </label>
      </div>

      {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
      {terminet?.length === 0 && (
        <p className="bosh">
          Nuk ka termine të hapura për këtë kërkim. <Link to="/krijo">Krijo një termin</Link> dhe gjej lojtarë.
        </p>
      )}
      {terminet && sipasDites(terminet).map(([dita, lista]) => (
        <section key={dita} className="dita">
          <h2>{dita}</h2>
          <ul className="lista">
            {lista.map((t) => <RreshtiTerminit key={t.id} termini={t} />)}
          </ul>
        </section>
      ))}
    </main>
  )
}

function sipasDites(terminet) {
  const ditet = new Map()
  for (const termini of terminet) {
    const dita = emriIDites(termini.fillimi)
    ditet.set(dita, [...(ditet.get(dita) || []), termini])
  }
  return [...ditet]
}
