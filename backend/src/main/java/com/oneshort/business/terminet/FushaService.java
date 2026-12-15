package com.oneshort.business.terminet;

import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perbashket.RregullException;
import com.oneshort.data.terminet.Fusha;
import com.oneshort.data.terminet.FushaRepository;
import com.oneshort.data.terminet.GjendjaTerminit;
import com.oneshort.data.terminet.Termini;
import com.oneshort.data.terminet.TerminiRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FushaService {

    private final FushaRepository fushaRepository;
    private final TerminiRepository terminiRepository;

    public FushaService(FushaRepository fushaRepository, TerminiRepository terminiRepository) {
        this.fushaRepository = fushaRepository;
        this.terminiRepository = terminiRepository;
    }

    public List<FushaDto> fushatAktive() {
        return fushaRepository.findByAktiveTrueOrderByQytetiAscEmriAsc().stream().map(FushaDto::nga).toList();
    }

    public List<FushaDto> teGjitha() {
        return fushaRepository.findAllByOrderByQytetiAscEmriAsc().stream().map(FushaDto::nga).toList();
    }

    public List<OrariDto> oraret(Long fushaId, LocalDate data) {
        Fusha fusha = merrFushen(fushaId);
        Set<Integer> oretEZena = terminiRepository
                .findByFushaIdAndFillimiBetweenAndGjendjaNot(fushaId, data.atStartOfDay(),
                        data.atTime(23, 59), GjendjaTerminit.ANULUAR)
                .stream()
                .map(Termini::getFillimi)
                .map(LocalDateTime::getHour)
                .collect(Collectors.toSet());

        List<OrariDto> oraret = new ArrayList<>();
        for (int ora = fusha.getOraHapjes(); ora < fusha.getOraMbylljes(); ora++) {
            boolean kaKaluar = data.atTime(ora, 0).isBefore(LocalDateTime.now());
            oraret.add(new OrariDto(ora, !kaKaluar && !oretEZena.contains(ora)));
        }
        return oraret;
    }

    @Transactional
    public FushaDto shto(KerkesaFushe kerkesa) {
        kontrolloOrarin(kerkesa);
        Fusha fusha = new Fusha(kerkesa.emri().trim(), kerkesa.qyteti().trim(), kerkesa.adresa().trim(),
                kerkesa.cmimiOre(), kerkesa.oraHapjes(), kerkesa.oraMbylljes());
        return FushaDto.nga(fushaRepository.save(fusha));
    }

    @Transactional
    public FushaDto ndrysho(Long id, KerkesaFushe kerkesa) {
        kontrolloOrarin(kerkesa);
        Fusha fusha = merrFushen(id);
        fusha.ndrysho(kerkesa.emri().trim(), kerkesa.qyteti().trim(), kerkesa.adresa().trim(),
                kerkesa.cmimiOre(), kerkesa.oraHapjes(), kerkesa.oraMbylljes());
        return FushaDto.nga(fushaRepository.save(fusha));
    }

    @Transactional
    public void ndryshoAktivizimin(Long id) {
        Fusha fusha = merrFushen(id);
        fusha.ndryshoAktivizimin();
        fushaRepository.save(fusha);
    }

    private void kontrolloOrarin(KerkesaFushe kerkesa) {
        if (kerkesa.oraHapjes() >= kerkesa.oraMbylljes()) {
            throw new RregullException("Ora e mbylljes duhet të jetë pas orës së hapjes.");
        }
    }

    public Fusha merrFushen(Long id) {
        return fushaRepository.findById(id)
                .orElseThrow(() -> new NukUGjetException("Fusha nuk u gjet."));
    }
}
