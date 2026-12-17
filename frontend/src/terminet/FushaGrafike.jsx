// pozitat e një ekipi në gjysmën e majtë të fushës (fusha është 200 x 120)
const POZITAT_NE_FUSHE = {
  5: [[12, 60], [38, 32], [38, 88], [70, 42], [70, 78]],
  6: [[12, 60], [36, 32], [36, 88], [58, 60], [82, 38], [82, 82]],
  7: [[12, 60], [34, 28], [34, 60], [34, 92], [60, 42], [60, 78], [84, 60]],
}

export default function FushaGrafike({ kapaciteti, vendeTeLira }) {
  const majtas = POZITAT_NE_FUSHE[kapaciteti / 2]
  const djathtas = majtas.map(([x, y]) => [200 - x, y])
  const vendet = [...majtas, ...djathtas]
  const teZena = kapaciteti - vendeTeLira

  return (
    <svg className="fusha-grafike" viewBox="0 0 200 120" role="img"
         aria-label={`${teZena} nga ${kapaciteti} lojtarë`}>
      <rect width="200" height="120" fill="#2f7f4c" />
      {[0, 2, 4, 6, 8].map((i) => (
        <rect key={i} x={i * 20} width="20" height="120" fill="#2a7545" />
      ))}
      <g fill="none" stroke="white" strokeOpacity="0.75" strokeWidth="1">
        <rect x="4" y="4" width="192" height="112" />
        <line x1="100" y1="4" x2="100" y2="116" />
        <circle cx="100" cy="60" r="16" />
        <path d="M4 36 H24 V84 H4" />
        <path d="M196 36 H176 V84 H196" />
      </g>
      {vendet.map(([x, y], i) => (
        i < teZena
          ? <circle key={i} cx={x} cy={y} r="5.5" fill="white" />
          : <circle key={i} className="vend-i-lire" cx={x} cy={y} r="5.5"
                    fill="#1d5633" stroke="#ff8a2b" strokeWidth="2" strokeDasharray="3.4 2" />
      ))}
    </svg>
  )
}
