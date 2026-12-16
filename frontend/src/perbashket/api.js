export async function dergo(metoda, rruga, trupi) {
  const pergjigja = await fetch('/api' + rruga, {
    method: metoda,
    headers: { 'Content-Type': 'application/json' },
    body: trupi ? JSON.stringify(trupi) : undefined,
  })

  const teksti = await pergjigja.text()
  const teDhenat = teksti ? lexoJson(teksti) : null

  // sesioni ka skaduar ose llogaria është bllokuar
  if (pergjigja.status === 401 && !rruga.startsWith('/perdoruesit/')) {
    window.location.href = '/kycu'
    return null
  }

  if (!pergjigja.ok) {
    const gabimi = new Error(teDhenat?.mesazhi || 'Serveri nuk po përgjigjet. Provo përsëri pas pak.')
    gabimi.statusi = pergjigja.status
    throw gabimi
  }
  return teDhenat
}

function lexoJson(teksti) {
  try {
    return JSON.parse(teksti)
  } catch {
    return null
  }
}

export const merr = (rruga) => dergo('GET', rruga)
export const shto = (rruga, trupi) => dergo('POST', rruga, trupi)
export const ndrysho = (rruga, trupi) => dergo('PUT', rruga, trupi)
