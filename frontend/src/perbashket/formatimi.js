const DITET = ['E diel', 'E hënë', 'E martë', 'E mërkurë', 'E enjte', 'E premte', 'E shtunë']
const MUAJT = ['janar', 'shkurt', 'mars', 'prill', 'maj', 'qershor', 'korrik', 'gusht',
  'shtator', 'tetor', 'nëntor', 'dhjetor']

export const POZITAT = {
  PORTIER: 'Portier',
  MBROJTES: 'Mbrojtës',
  MESFUSHOR: 'Mesfushor',
  SULMUES: 'Sulmues',
}

export const GJENDJA_TERMINIT = {
  HAPUR: 'Hapur',
  PLOT: 'Plot',
  ANULUAR: 'Anuluar',
  PERFUNDUAR: 'Përfunduar',
}

export function dataIso(data) {
  const muaji = String(data.getMonth() + 1).padStart(2, '0')
  const dita = String(data.getDate()).padStart(2, '0')
  return `${data.getFullYear()}-${muaji}-${dita}`
}

export function shtoDite(data, dite) {
  const eRe = new Date(data)
  eRe.setDate(eRe.getDate() + dite)
  return eRe
}

export function emriIDites(koha) {
  const data = new Date(koha)
  const sot = new Date()
  const pjesa = `${data.getDate()} ${MUAJT[data.getMonth()]}`

  if (dataIso(data) === dataIso(sot)) return `Sot, ${pjesa}`
  if (dataIso(data) === dataIso(shtoDite(sot, 1))) return `Nesër, ${pjesa}`
  return `${DITET[data.getDay()]}, ${pjesa}`
}

export function ora(koha) {
  return koha.slice(11, 16)
}

export function oraEPlote(numri) {
  return String(numri).padStart(2, '0') + ':00'
}

export function euro(vlera) {
  return Number(vlera).toFixed(2).replace('.', ',') + ' €'
}

export function mungojne(vende) {
  if (vende === 0) return 'Plot'
  return vende === 1 ? 'Mungon 1 lojtar' : `Mungojnë ${vende} lojtarë`
}
