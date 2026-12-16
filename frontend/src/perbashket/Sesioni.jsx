import { createContext, useContext, useEffect, useState } from 'react'
import { merr } from './api'

const SesioniContext = createContext(null)

export function Sesioni({ children }) {
  const [perdoruesi, setPerdoruesi] = useState(null)
  const [dukeNgarkuar, setDukeNgarkuar] = useState(true)

  useEffect(() => {
    merr('/perdoruesit/une')
      .then(setPerdoruesi)
      .catch(() => setPerdoruesi(null))
      .finally(() => setDukeNgarkuar(false))
  }, [])

  if (dukeNgarkuar) return null

  return (
    <SesioniContext.Provider value={{ perdoruesi, setPerdoruesi }}>
      {children}
    </SesioniContext.Provider>
  )
}

export const useSesioni = () => useContext(SesioniContext)
