import { NavLink, useNavigate } from 'react-router-dom'
import { shto } from './api'
import { useSesioni } from './Sesioni'
import NumriNjoftimeve from '../njoftimet/NumriNjoftimeve'

export default function Koka() {
  const { perdoruesi, setPerdoruesi } = useSesioni()
  const navigo = useNavigate()

  async function dil() {
    await shto('/perdoruesit/dil')
    setPerdoruesi(null)
    navigo('/kycu')
  }

  return (
    <header className="koka">
      <div className="koka-brenda">
        <NavLink to="/" className="logo">OneShort</NavLink>
        <nav>
          <NavLink to="/" end>Terminet</NavLink>
          <NavLink to="/te-miat">Të miat</NavLink>
          <NavLink to="/njoftimet">Njoftimet <NumriNjoftimeve /></NavLink>
          {perdoruesi.roli === 'ADMIN' && <NavLink to="/admin">Paneli</NavLink>}
        </nav>
        <div className="koka-djathtas">
          <NavLink to="/krijo" className="butoni kryesor">Krijo termin</NavLink>
          <NavLink to="/profili" className="emri">{perdoruesi.emri}</NavLink>
          <button className="lidhje" onClick={dil}>Dil</button>
        </div>
      </div>
    </header>
  )
}
