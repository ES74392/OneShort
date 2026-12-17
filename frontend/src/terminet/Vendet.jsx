// rreshti i vogël me pikë: e mbushur = lojtar, e zbrazët = vend i lirë
export default function Vendet({ kapaciteti, vendeTeLira }) {
  const teZena = kapaciteti - vendeTeLira
  const pikat = Array.from({ length: kapaciteti }, (_, i) => i < teZena)
  const gjysma = kapaciteti / 2

  return (
    <span className="vendet" aria-hidden="true">
      {[pikat.slice(0, gjysma), pikat.slice(gjysma)].map((ekipi, e) => (
        <span key={e} className="ekipi">
          {ekipi.map((zene, i) => <i key={i} className={zene ? 'pika' : 'pika lire'} />)}
        </span>
      ))}
    </span>
  )
}
