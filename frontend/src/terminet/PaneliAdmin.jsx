import { useState } from 'react'
import { Navigate } from 'react-router-dom'
import { useSesioni } from '../perbashket/Sesioni'
import AdminPerdoruesit from '../perdoruesit/AdminPerdoruesit'
import AdminFushat from './AdminFushat'
import AdminTerminet from './AdminTerminet'
import Statistikat from './Statistikat'

const SKEDAT = {
  statistikat: { emri: 'Statistikat', Faqja: Statistikat },
  fushat: { emri: 'Fushat', Faqja: AdminFushat },
  terminet: { emri: 'Terminet', Faqja: AdminTerminet },
  perdoruesit: { emri: 'Përdoruesit', Faqja: AdminPerdoruesit },
}

export default function PaneliAdmin() {
  const { perdoruesi } = useSesioni()
  const [skeda, setSkeda] = useState('statistikat')
  const { Faqja } = SKEDAT[skeda]

  if (perdoruesi.roli !== 'ADMIN') return <Navigate to="/" replace />

  return (
    <main className="faqja">
      <h1>Paneli i administratorit</h1>
      <nav className="skedat" aria-label="Pjesët e panelit">
        {Object.entries(SKEDAT).map(([celesi, s]) => (
          <button key={celesi} className={skeda === celesi ? 'skeda aktive' : 'skeda'}
                  aria-current={skeda === celesi ? 'page' : undefined}
                  onClick={() => setSkeda(celesi)}>
            {s.emri}
          </button>
        ))}
      </nav>
      <Faqja />
    </main>
  )
}
