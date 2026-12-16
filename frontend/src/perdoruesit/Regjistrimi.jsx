import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { shto } from '../perbashket/api'
import { POZITAT } from '../perbashket/formatimi'
import { useSesioni } from '../perbashket/Sesioni'
import Hyrja from './Hyrja'

export default function Regjistrimi() {
  const { setPerdoruesi } = useSesioni()
  const navigo = useNavigate()
  const [gabimi, setGabimi] = useState('')

  async function regjistrohu(ngjarja) {
    ngjarja.preventDefault()
    const teDhenat = Object.fromEntries(new FormData(ngjarja.target))
    try {
      setPerdoruesi(await shto('/perdoruesit/regjistrohu', teDhenat))
      navigo('/')
    } catch (e) {
      setGabimi(e.message)
    }
  }

  return (
    <Hyrja>
      <h2>Regjistrohu</h2>
      <form className="forma" onSubmit={regjistrohu}>
        <div className="dy-kolona">
          <label>Emri
            <input name="emri" required autoComplete="given-name" />
          </label>
          <label>Mbiemri
            <input name="mbiemri" required autoComplete="family-name" />
          </label>
        </div>
        <label>Emaili
          <input name="email" type="email" required autoComplete="email" />
        </label>
        <label>Fjalëkalimi (së paku 8 karaktere)
          <input name="fjalekalimi" type="password" minLength={8} required autoComplete="new-password" />
        </label>
        <div className="dy-kolona">
          <label>Telefoni
            <input name="telefoni" type="tel" required autoComplete="tel" />
          </label>
          <label>Pozita
            <select name="pozita">
              {Object.entries(POZITAT).map(([vlera, emri]) => (
                <option key={vlera} value={vlera}>{emri}</option>
              ))}
            </select>
          </label>
        </div>
        {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
        <button className="butoni kryesor">Regjistrohu</button>
      </form>
      <p>Ke llogari? <Link to="/kycu">Kyçu</Link></p>
    </Hyrja>
  )
}
