import { Link } from 'react-router-dom'
import { GJENDJA_TERMINIT, emriIDites, euro, mungojne, ora } from '../perbashket/formatimi'
import Vendet from './Vendet'

export default function RreshtiTerminit({ termini, meDate, shtese }) {
  const aktiv = termini.gjendja === 'HAPUR' || termini.gjendja === 'PLOT'

  return (
    <li className="rreshti">
      <Link to={`/terminet/${termini.id}`}>
        <span className="rreshti-ora">{ora(termini.fillimi)}</span>
        <span className="rreshti-fusha">
          <strong>{termini.fusha}</strong>
          <span>{meDate ? emriIDites(termini.fillimi) : `${termini.qyteti}, ${termini.adresa}`}</span>
        </span>
        <span className="rreshti-vendet">
          <Vendet kapaciteti={termini.kapaciteti} vendeTeLira={termini.vendeTeLira} />
          <span className={aktiv && termini.vendeTeLira > 0 ? 'mungojne' : ''}>
            {aktiv ? mungojne(termini.vendeTeLira) : GJENDJA_TERMINIT[termini.gjendja]}
          </span>
        </span>
        <span className="rreshti-cmimi">
          {shtese ?? <><strong>{euro(termini.cmimiPerLojtar)}</strong><span>për lojtar</span></>}
        </span>
      </Link>
    </li>
  )
}
