import { useState } from 'react'
import { Link } from 'react-router-dom'
import { ndrysho } from '../perbashket/api'
import { POZITAT } from '../perbashket/formatimi'
import Besueshmeria from './Besueshmeria'

export default function ListaLojtareve({ termini, pjesemarrjet, organizator, shenoMungesat, pasNdryshimit }) {
  const [gabimi, setGabimi] = useState('')
  const nePritje = pjesemarrjet.filter((p) => p.gjendja === 'NE_PRITJE')
  const tePranuar = pjesemarrjet.filter((p) => p.gjendja === 'PRANUAR')

  async function vepro(rruga) {
    try {
      await ndrysho(rruga)
      setGabimi('')
      pasNdryshimit()
    } catch (e) {
      setGabimi(e.message)
    }
  }

  const emri = (p) => <Link to={`/lojtaret/${p.lojtariId}`}><strong>{p.lojtari}</strong></Link>

  return (
    <>
      {organizator && (
        <section className="lojtaret">
          <h2>Kërkesat</h2>
          {nePritje.length === 0 && <p className="bosh">Nuk ka kërkesa të reja.</p>}
          <ul>
            {nePritje.map((p) => (
              <li key={p.id}>
                <span>
                  {emri(p)} {POZITAT[p.pozita]}, {p.telefoni} <Besueshmeria vlera={p.besueshmeria} />
                </span>
                <span className="vendimi">
                  <button className="butoni kryesor" disabled={termini.vendeTeLira === 0}
                          onClick={() => vepro(`/pjesemarrjet/${p.id}/prano`)}>Prano</button>
                  <button className="butoni" onClick={() => vepro(`/pjesemarrjet/${p.id}/refuzo`)}>Refuzo</button>
                </span>
              </li>
            ))}
          </ul>
        </section>
      )}

      <section className="lojtaret">
        <h2>Lojtarët</h2>
        {shenoMungesat && <p className="ndihme">Termini përfundoi. Shëno kush nuk erdhi.</p>}
        <ul>
          <li>
            <span><strong>{termini.organizatori}</strong> Organizator</span>
          </li>
          {tePranuar.map((p) => (
            <li key={p.id} className={p.mungoi ? 'mungoi' : ''}>
              <span>
                {emri(p)} {POZITAT[p.pozita]}{p.telefoni && `, ${p.telefoni}`}
                {p.mungoi && <span className="vula-mungese">Mungoi</span>}
              </span>
              {shenoMungesat && (
                <button className="butoni" onClick={() => vepro(`/pjesemarrjet/${p.id}/mungesa`)}>
                  {p.mungoi ? 'Erdhi' : 'Nuk erdhi'}
                </button>
              )}
            </li>
          ))}
        </ul>
        {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
      </section>
    </>
  )
}
