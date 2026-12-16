import FushaGrafike from '../terminet/FushaGrafike'

// pamja e përbashkët për faqet Kyçu dhe Regjistrohu
export default function Hyrja({ children }) {
  return (
    <div className="hyrja">
      <section className="hyrja-fusha">
        <p className="logo">OneShort</p>
        <div className="hyrja-grafika">
          <FushaGrafike kapaciteti={10} vendeTeLira={1} />
        </div>
        <h1>Mungon edhe një lojtar?</h1>
        <p>Gjeje këtu. Ose gjej një termin ku mungon pikërisht ti.</p>
      </section>
      <section className="hyrja-forma">{children}</section>
    </div>
  )
}
