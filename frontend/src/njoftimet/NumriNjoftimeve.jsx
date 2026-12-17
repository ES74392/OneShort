import { useEffect, useState } from 'react'
import { useLocation } from 'react-router-dom'
import { merr } from '../perbashket/api'

const NJE_MINUTE = 60000

export default function NumriNjoftimeve() {
  const { pathname } = useLocation()
  const [numri, setNumri] = useState(0)

  useEffect(() => {
    const kontrollo = () => merr('/njoftimet/palexuara').then(setNumri).catch(() => {})
    kontrollo()
    window.addEventListener('njoftimet-u-lexuan', kontrollo)
    const intervali = setInterval(kontrollo, NJE_MINUTE)
    return () => {
      window.removeEventListener('njoftimet-u-lexuan', kontrollo)
      clearInterval(intervali)
    }
  }, [pathname])

  if (numri === 0) return null
  return <span className="numri-njoftimeve">{numri}</span>
}
