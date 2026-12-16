import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { shto } from '../perbashket/api'
import { useSesioni } from '../perbashket/Sesioni'
import Hyrja from './Hyrja'

export default function Kycja() {
  const { setPerdoruesi } = useSesioni()
  const navigo = useNavigate()
  const [gabimi, setGabimi] = useState('')

  async function kycu(ngjarja) {
    ngjarja.preventDefault()
    const teDhenat = Object.fromEntries(new FormData(ngjarja.target))
    try {
      setPerdoruesi(await shto('/perdoruesit/kycu', teDhenat))
      navigo('/')
    } catch (e) {
      setGabimi(e.message)
    }
  }

  return (
    <Hyrja>
      <h2>Kyçu</h2>
      <form className="forma" onSubmit={kycu}>
        <label>Emaili
          <input name="email" type="email" required autoComplete="email" />
        </label>
        <label>Fjalëkalimi
          <input name="fjalekalimi" type="password" required autoComplete="current-password" />
        </label>
        {gabimi && <p className="gabimi" role="alert">{gabimi}</p>}
        <button className="butoni kryesor">Kyçu</button>
      </form>
      <p>Nuk ke llogari? <Link to="/regjistrohu">Regjistrohu</Link></p>
    </Hyrja>
  )
}
