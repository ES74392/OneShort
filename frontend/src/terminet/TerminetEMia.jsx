import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { merr } from '../perbashket/api'
import PjesemarrjetEMia from '../pjesemarrja/PjesemarrjetEMia'
import RreshtiTerminit from './RreshtiTerminit'

export default function TerminetEMia() {
  const [terminet, setTerminet] = useState([])
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    merr('/terminet/te-miat').then(setTerminet).catch((e) => setGabimi(e.message))
  }, [])

  return (
    <main className="faqja">
      <h1>Terminet e mia</h1>
      {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}

      <section className="dita">
        <h2>Ku luaj</h2>
        <PjesemarrjetEMia />
      </section>

      <section className="dita">
        <h2>Që i kam krijuar</h2>
        {terminet.length === 0 && (
          <p className="bosh">Nuk ke krijuar asnjë termin. <Link to="/krijo">Krijo terminin e parë</Link></p>
        )}
        <ul className="lista">
          {terminet.map((t) => <RreshtiTerminit key={t.id} termini={t} meDate />)}
        </ul>
      </section>
    </main>
  )
}
