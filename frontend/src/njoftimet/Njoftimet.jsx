import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { merr, ndrysho } from '../perbashket/api'
import { emriIDites, ora } from '../perbashket/formatimi'

export default function Njoftimet() {
  const navigo = useNavigate()
  const [njoftimet, setNjoftimet] = useState(null)
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    merr('/njoftimet').then(setNjoftimet).catch((e) => setGabimi(e.message))
  }, [])

  async function hap(njoftimi) {
    try {
      if (!njoftimi.lexuar) await ndrysho(`/njoftimet/${njoftimi.id}/lexo`)
      navigo(`/terminet/${njoftimi.terminiId}`)
    } catch (e) {
      setGabimi(e.message)
    }
  }

  async function lexoTeGjitha() {
    try {
      await ndrysho('/njoftimet/lexo-te-gjitha')
      setNjoftimet(njoftimet.map((n) => ({ ...n, lexuar: true })))
      window.dispatchEvent(new Event('njoftimet-u-lexuan'))
    } catch (e) {
      setGabimi(e.message)
    }
  }

  const kaTePalexuara = njoftimet?.some((n) => !n.lexuar)

  return (
    <main className="faqja">
      <h1>Njoftimet</h1>
      {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
      {njoftimet?.length === 0 && (
        <p className="bosh">Nuk ke njoftime. Këtu shfaqen kërkesat dhe ndryshimet e termineve të tua.</p>
      )}
      {kaTePalexuara && (
        <button className="lidhje" onClick={lexoTeGjitha}>Shëno të gjitha si të lexuara</button>
      )}
      <ul className="njoftimet">
        {njoftimet?.map((n) => (
          <li key={n.id} className={n.lexuar ? '' : 'i-ri'}>
            <button onClick={() => hap(n)}>
              <span>{n.mesazhi}</span>
              <time>{emriIDites(n.krijuarMe)}, {ora(n.krijuarMe)}</time>
            </button>
          </li>
        ))}
      </ul>
    </main>
  )
}
