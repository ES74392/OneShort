package com.oneshort.business.terminet;

import com.oneshort.business.ngjarjet.Ngjarja;
import com.oneshort.business.ngjarjet.ShperndaresiNgjarjeve;
import com.oneshort.business.perbashket.NdalohetException;
import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perbashket.RregullException;
import com.oneshort.business.perdoruesit.PerdoruesiService;
import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.terminet.Fusha;
import com.oneshort.data.terminet.GjendjaTerminit;
import com.oneshort.data.terminet.Termini;
import com.oneshort.data.terminet.TerminiRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TerminiService {

    private static final List<GjendjaTerminit> GJENDJET_AKTIVE =
            List.of(GjendjaTerminit.HAPUR, GjendjaTerminit.PLOT);

    private final TerminiRepository terminiRepository;
    private final TerminiFactory terminiFactory;
    private final FushaService fushaService;
    private final PerdoruesiService perdoruesiService;
    private final ShperndaresiNgjarjeve shperndaresi;

    public TerminiService(TerminiRepository terminiRepository, TerminiFactory terminiFactory,
                          FushaService fushaService, PerdoruesiService perdoruesiService,
                          ShperndaresiNgjarjeve shperndaresi) {
        this.terminiRepository = terminiRepository;
        this.terminiFactory = terminiFactory;
        this.fushaService = fushaService;
        this.perdoruesiService = perdoruesiService;
        this.shperndaresi = shperndaresi;
    }

    public List<TerminiDto> kerko(String qyteti, LocalDate data, String formati) {
        return terminiRepository
                .findByGjendjaAndFillimiAfterOrderByFillimiAsc(GjendjaTerminit.HAPUR, LocalDateTime.now())
                .stream()
                .filter(t -> qyteti == null || qyteti.isBlank() || t.getFusha().getQyteti().equals(qyteti))
                .filter(t -> data == null || t.getFillimi().toLocalDate().equals(data))
                .filter(t -> formati == null || formati.isBlank() || t.getFormati().getEmri().equals(formati))
                .map(TerminiDto::nga)
                .toList();
    }

    public TerminiDto gjej(Long id) {
        return TerminiDto.nga(merrTerminin(id));
    }

    public List<TerminiDto> terminetEMia(Long organizatoriId) {
        return terminiRepository.findByOrganizatoriIdOrderByFillimiDesc(organizatoriId)
                .stream().map(TerminiDto::nga).toList();
    }

    public List<TerminiDto> teGjitha() {
        return terminiRepository.findAllByOrderByFillimiDesc().stream().map(TerminiDto::nga).toList();
    }

    @Transactional
    public TerminiDto krijo(KerkesaTermin kerkesa, Long organizatoriId) {
        Fusha fusha = fushaService.merrFushen(kerkesa.fushaId());
        Perdoruesi organizatori = perdoruesiService.merrPerdoruesin(organizatoriId);

        if (!fusha.isAktive()) {
            throw new RregullException("Kjo fushë nuk pranon termine për momentin.");
        }
        if (terminiRepository.existsByFushaIdAndFillimiAndGjendjaNot(
                fusha.getId(), kerkesa.fillimi(), GjendjaTerminit.ANULUAR)) {
            throw new RregullException("Fusha është e zënë në këtë orë.");
        }
        Termini termini = terminiFactory.krijo(kerkesa, fusha, organizatori);
        return TerminiDto.nga(terminiRepository.save(termini));
    }

    @Transactional
    public void anulo(Long id, Long perdoruesiId) {
        Termini termini = merrTerminin(id);
        if (!termini.getOrganizatori().getId().equals(perdoruesiId)) {
            throw new NdalohetException("Vetëm organizatori mund ta anulojë terminin.");
        }
        anuloTerminin(termini);
    }

    @Transactional
    public void anuloNgaAdmini(Long id) {
        anuloTerminin(merrTerminin(id));
    }

    private void anuloTerminin(Termini termini) {
        if (!termini.eshteAktiv()) {
            throw new RregullException("Ky termin nuk mund të anulohet.");
        }
        termini.setGjendja(GjendjaTerminit.ANULUAR);
        terminiRepository.save(termini);
        shperndaresi.publiko(new Ngjarja(LlojiNgjarjes.TERMINI_U_ANULUA, termini));
    }

    // ----- sherbimet per modulet e tjera -----

    public Termini merrTerminin(Long id) {
        return terminiRepository.findById(id)
                .orElseThrow(() -> new NukUGjetException("Termini nuk u gjet."));
    }

    public void zeVend(Termini termini) {
        if (termini.vendeTeLira() == 0) {
            throw new RregullException("Termini është i plotë.");
        }
        termini.shtoLojtar();
        terminiRepository.save(termini);

        if (termini.getGjendja() == GjendjaTerminit.PLOT) {
            shperndaresi.publiko(new Ngjarja(LlojiNgjarjes.TERMINI_U_PLOTESUA, termini));
        }
    }

    public void liroVend(Termini termini) {
        termini.largoLojtar();
        terminiRepository.save(termini);
    }

    public List<Termini> terminetNdermjet(LocalDateTime nga, LocalDateTime deri) {
        return terminiRepository.findByFillimiBetweenAndGjendjaIn(nga, deri, GJENDJET_AKTIVE);
    }

    // cdo 10 minuta mbyllen terminet qe jane luajtur
    @Scheduled(fixedDelay = 600_000)
    @Transactional
    public void mbyllTerminetELuajtura() {
        LocalDateTime njeOreMePare = LocalDateTime.now().minusHours(1);
        for (Termini termini : terminiRepository.findByFillimiBeforeAndGjendjaIn(njeOreMePare, GJENDJET_AKTIVE)) {
            termini.setGjendja(GjendjaTerminit.PERFUNDUAR);
            terminiRepository.save(termini);
        }
    }
}
