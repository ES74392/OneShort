import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { merr } from '../perbashket/api'
import RreshtiTerminit from '../terminet/RreshtiTerminit'

const GJENDJA = {
  NE_PRITJE: 'Në pritje',
  PRANUAR: 'Pranuar',
  REFUZUAR: 'Refuzuar',
  LARGUAR: 'U largove',
}

export default function PjesemarrjetEMia() {
  const [pjesemarrjet, setPjesemarrjet] = useState([])
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    merr('/pjesemarrjet/te-miat').then(setPjesemarrjet).catch((e) => setGabimi(e.message))
  }, [])

  if (gabimi) return <p className="gabimi" role="alert">{gabimi}</p>
  if (pjesemarrjet.length === 0) {
    return <p className="bosh">Nuk je në asnjë termin. <Link to="/">Shiko terminet e hapura</Link></p>
  }

  return (
    <ul className="lista">
      {pjesemarrjet.map((p) => (
        <RreshtiTerminit key={p.id} termini={p.termini} meDate
                         shtese={<span className={'gjendja ' + p.gjendja}>{GJENDJA[p.gjendja]}</span>} />
      ))}
    </ul>
  )
}
