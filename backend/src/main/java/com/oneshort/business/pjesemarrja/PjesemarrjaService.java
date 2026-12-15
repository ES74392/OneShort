package com.oneshort.business.pjesemarrja;

import com.oneshort.business.ngjarjet.Ngjarja;
import com.oneshort.business.ngjarjet.ShperndaresiNgjarjeve;
import com.oneshort.business.perbashket.NdalohetException;
import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perbashket.RregullException;
import com.oneshort.business.perdoruesit.PerdoruesiService;
import com.oneshort.business.terminet.TerminiService;
import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.perdoruesit.Pozita;
import com.oneshort.data.pjesemarrja.GjendjaPjesemarrjes;
import com.oneshort.data.pjesemarrja.Pjesemarrja;
import com.oneshort.data.pjesemarrja.PjesemarrjaRepository;
import com.oneshort.data.terminet.GjendjaTerminit;
import com.oneshort.data.terminet.MenyraPranimit;
import com.oneshort.data.terminet.Termini;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PjesemarrjaService {

    private static final List<GjendjaPjesemarrjes> AKTIVE =
            List.of(GjendjaPjesemarrjes.NE_PRITJE, GjendjaPjesemarrjes.PRANUAR);

    private final PjesemarrjaRepository pjesemarrjaRepository;
    private final TerminiService terminiService;
    private final PerdoruesiService perdoruesiService;
    private final ShperndaresiNgjarjeve shperndaresi;
    private final List<StrategjiaPranimit> strategjite;

    public PjesemarrjaService(PjesemarrjaRepository pjesemarrjaRepository, TerminiService terminiService,
                              PerdoruesiService perdoruesiService, ShperndaresiNgjarjeve shperndaresi,
                              List<StrategjiaPranimit> strategjite) {
        this.pjesemarrjaRepository = pjesemarrjaRepository;
        this.terminiService = terminiService;
        this.perdoruesiService = perdoruesiService;
        this.shperndaresi = shperndaresi;
        this.strategjite = strategjite;
    }

    @Transactional
    public PjesemarrjaDto dergoKerkese(KerkesaPjesemarrje kerkesa, Long lojtariId) {
        Termini termini = terminiService.merrTerminin(kerkesa.terminiId());
        Perdoruesi lojtari = perdoruesiService.merrPerdoruesin(lojtariId);
        Pjesemarrja pjesemarrja = pjesemarrjaRepository
                .findByTerminiIdAndLojtariId(termini.getId(), lojtariId)
                .orElseGet(() -> new Pjesemarrja(termini, lojtari));
        kontrollo(pjesemarrja, termini, lojtariId);

        StrategjiaPranimit strategjia = gjejStrategjine(termini.getMenyraPranimit());
        pjesemarrja.dergo(Pozita.valueOf(kerkesa.pozita()), strategjia.gjendjaFillestare());
        pjesemarrjaRepository.save(pjesemarrja);
        shperndaresi.publiko(new Ngjarja(strategjia.ngjarja(), termini, lojtari));

        if (pjesemarrja.getGjendja() == GjendjaPjesemarrjes.PRANUAR) {
            terminiService.zeVend(termini);
        }
        return PjesemarrjaDto.nga(pjesemarrja, false, null);
    }

    @Transactional
    public void prano(Long id, Long organizatoriId) {
        Pjesemarrja pjesemarrja = merrKerkesenNePritje(id, organizatoriId);
        pjesemarrja.setGjendja(GjendjaPjesemarrjes.PRANUAR);
        pjesemarrjaRepository.save(pjesemarrja);
        publiko(LlojiNgjarjes.KERKESA_U_PRANUA, pjesemarrja);
        terminiService.zeVend(pjesemarrja.getTermini());
    }

    @Transactional
    public void refuzo(Long id, Long organizatoriId) {
        Pjesemarrja pjesemarrja = merrKerkesenNePritje(id, organizatoriId);
        pjesemarrja.setGjendja(GjendjaPjesemarrjes.REFUZUAR);
        pjesemarrjaRepository.save(pjesemarrja);
        publiko(LlojiNgjarjes.KERKESA_U_REFUZUA, pjesemarrja);
    }

    @Transactional
    public void largohu(Long id, Long lojtariId) {
        Pjesemarrja pjesemarrja = merr(id);
        Termini termini = pjesemarrja.getTermini();

        if (!pjesemarrja.getLojtari().getId().equals(lojtariId)) {
            throw new NdalohetException("Nuk mund ta largosh një lojtar tjetër.");
        }
        if (!pjesemarrja.eshteAktive() || !termini.eshteAktiv()
                || termini.getFillimi().isBefore(LocalDateTime.now())) {
            throw new RregullException("Nuk mund të largohesh nga ky termin.");
        }
        boolean ishtePranuar = pjesemarrja.getGjendja() == GjendjaPjesemarrjes.PRANUAR;
        pjesemarrja.setGjendja(GjendjaPjesemarrjes.LARGUAR);
        pjesemarrjaRepository.save(pjesemarrja);

        if (ishtePranuar) {
            terminiService.liroVend(termini);
            publiko(LlojiNgjarjes.LOJTARI_U_LARGUA, pjesemarrja);
        }
    }

    public List<PjesemarrjaDto> listaETerminit(Long terminiId, Long perdoruesiId) {
        Termini termini = terminiService.merrTerminin(terminiId);
        boolean organizator = termini.getOrganizatori().getId().equals(perdoruesiId);

        return pjesemarrjaRepository.findByTerminiIdAndGjendjaInOrderByDerguarMeAsc(terminiId, AKTIVE)
                .stream()
                .filter(p -> organizator || p.getGjendja() == GjendjaPjesemarrjes.PRANUAR)
                .map(p -> PjesemarrjaDto.nga(p, organizator, besueshmeria(p.getLojtari().getId())))
                .toList();
    }

    @Transactional
    public void ndryshoMungesen(Long id, Long organizatoriId) {
        Pjesemarrja pjesemarrja = merr(id);
        Termini termini = pjesemarrja.getTermini();

        if (!termini.getOrganizatori().getId().equals(organizatoriId)) {
            throw new NdalohetException("Vetëm organizatori i shënon mungesat.");
        }
        if (termini.getGjendja() != GjendjaTerminit.PERFUNDUAR) {
            throw new RregullException("Mungesat shënohen pasi të përfundojë termini.");
        }
        if (pjesemarrja.getGjendja() != GjendjaPjesemarrjes.PRANUAR) {
            throw new RregullException("Ky lojtar nuk ishte i pranuar në termin.");
        }
        pjesemarrja.ndryshoMungesen();
        pjesemarrjaRepository.save(pjesemarrja);

        if (pjesemarrja.isMungoi()) {
            publiko(LlojiNgjarjes.LOJTARI_MUNGOI, pjesemarrja);
        }
    }

    public ProfiliDto profili(Long lojtariId) {
        Perdoruesi lojtari = perdoruesiService.merrPerdoruesin(lojtariId);
        long luajtura = lojeTeLuajtura(lojtariId);
        long mungesa = pjesemarrjaRepository.countByLojtariIdAndMungoiTrue(lojtariId);
        return new ProfiliDto(lojtari.getId(), lojtari.emriIPlote(), lojtari.getPozita().name(),
                luajtura, mungesa, besueshmeria(lojtariId));
    }

    // sa perqind te lojerave ka ardhur lojtari
    private Integer besueshmeria(Long lojtariId) {
        long luajtura = lojeTeLuajtura(lojtariId);
        if (luajtura == 0) {
            return null;
        }
        long mungesa = pjesemarrjaRepository.countByLojtariIdAndMungoiTrue(lojtariId);
        return (int) Math.round(100.0 * (luajtura - mungesa) / luajtura);
    }

    private long lojeTeLuajtura(Long lojtariId) {
        return pjesemarrjaRepository.countByLojtariIdAndGjendjaAndTerminiGjendja(
                lojtariId, GjendjaPjesemarrjes.PRANUAR, GjendjaTerminit.PERFUNDUAR);
    }

    public List<PjesemarrjaImeDto> teMiat(Long lojtariId) {
        return pjesemarrjaRepository.findByLojtariIdOrderByDerguarMeDesc(lojtariId)
                .stream().map(PjesemarrjaImeDto::nga).toList();
    }

    // ----- sherbimet per modulin Njoftimet -----

    public List<Long> lojtaretAktive(Long terminiId) {
        return lojtaretMeGjendje(terminiId, AKTIVE);
    }

    public List<Long> lojtaretEPranuar(Long terminiId) {
        return lojtaretMeGjendje(terminiId, List.of(GjendjaPjesemarrjes.PRANUAR));
    }

    private List<Long> lojtaretMeGjendje(Long terminiId, List<GjendjaPjesemarrjes> gjendjet) {
        return pjesemarrjaRepository.findByTerminiIdAndGjendjaInOrderByDerguarMeAsc(terminiId, gjendjet)
                .stream().map(p -> p.getLojtari().getId()).toList();
    }

    private void kontrollo(Pjesemarrja pjesemarrja, Termini termini, Long lojtariId) {
        if (termini.getOrganizatori().getId().equals(lojtariId)) {
            throw new RregullException("Ti je organizatori i këtij termini.");
        }
        if (termini.getGjendja() != GjendjaTerminit.HAPUR || termini.getFillimi().isBefore(LocalDateTime.now())) {
            throw new RregullException("Ky termin nuk pranon më lojtarë.");
        }
        if (pjesemarrja.eshteAktive()) {
            throw new RregullException("E ke dërguar tashmë kërkesën për këtë termin.");
        }
        if (pjesemarrja.getGjendja() == GjendjaPjesemarrjes.REFUZUAR) {
            throw new RregullException("Organizatori e ka refuzuar kërkesën tënde.");
        }
    }

    private Pjesemarrja merrKerkesenNePritje(Long id, Long organizatoriId) {
        Pjesemarrja pjesemarrja = merr(id);
        if (!pjesemarrja.getTermini().getOrganizatori().getId().equals(organizatoriId)) {
            throw new NdalohetException("Vetëm organizatori vendos për kërkesat.");
        }
        if (pjesemarrja.getGjendja() != GjendjaPjesemarrjes.NE_PRITJE || !pjesemarrja.getTermini().eshteAktiv()) {
            throw new RregullException("Kjo kërkesë nuk është më në pritje.");
        }
        return pjesemarrja;
    }

    private Pjesemarrja merr(Long id) {
        return pjesemarrjaRepository.findById(id)
                .orElseThrow(() -> new NukUGjetException("Kërkesa nuk u gjet."));
    }

    private StrategjiaPranimit gjejStrategjine(MenyraPranimit menyra) {
        return strategjite.stream()
                .filter(s -> s.menyra() == menyra)
                .findFirst()
                .orElseThrow(() -> new RregullException("Mënyra e pranimit nuk ekziston."));
    }

    private void publiko(LlojiNgjarjes lloji, Pjesemarrja pjesemarrja) {
        shperndaresi.publiko(new Ngjarja(lloji, pjesemarrja.getTermini(), pjesemarrja.getLojtari()));
    }
}
