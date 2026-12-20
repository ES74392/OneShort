import { BrowserRouter, Navigate, Outlet, Route, Routes } from 'react-router-dom'
import Koka from './perbashket/Koka'
import { Sesioni, useSesioni } from './perbashket/Sesioni'
import Kycja from './perdoruesit/Kycja'
import Regjistrimi from './perdoruesit/Regjistrimi'
import ListaTermineve from './terminet/ListaTermineve'
import DetajetTerminit from './terminet/DetajetTerminit'
import KrijoTermin from './terminet/KrijoTermin'
import TerminetEMia from './terminet/TerminetEMia'
import PaneliAdmin from './terminet/PaneliAdmin'
import Njoftimet from './njoftimet/Njoftimet'
import Profili from './pjesemarrja/Profili'

function VetemTeKycur() {
  const { perdoruesi } = useSesioni()
  if (!perdoruesi) return <Navigate to="/kycu" replace />
  return (
    <>
      <Koka />
      <Outlet />
    </>
  )
}

export default function App() {
  return (
    <Sesioni>
      <BrowserRouter>
        <Routes>
          <Route path="/kycu" element={<Kycja />} />
          <Route path="/regjistrohu" element={<Regjistrimi />} />
          <Route element={<VetemTeKycur />}>
            <Route path="/" element={<ListaTermineve />} />
            <Route path="/terminet/:id" element={<DetajetTerminit />} />
            <Route path="/krijo" element={<KrijoTermin />} />
            <Route path="/te-miat" element={<TerminetEMia />} />
            <Route path="/njoftimet" element={<Njoftimet />} />
            <Route path="/admin" element={<PaneliAdmin />} />
            <Route path="/profili" element={<Profili />} />
            <Route path="/lojtaret/:id" element={<Profili />} />
          </Route>
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </BrowserRouter>
    </Sesioni>
  )
}
