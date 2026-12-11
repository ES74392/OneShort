package com.oneshort.business.perdoruesit;

import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perbashket.RregullException;
import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.perdoruesit.PerdoruesiRepository;
import com.oneshort.data.perdoruesit.Pozita;
import com.oneshort.data.perdoruesit.Roli;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PerdoruesiService {

    private final PerdoruesiRepository perdoruesiRepository;
    private final BCryptPasswordEncoder enkriptuesi = new BCryptPasswordEncoder();

    public PerdoruesiService(PerdoruesiRepository perdoruesiRepository) {
        this.perdoruesiRepository = perdoruesiRepository;
    }

    @Transactional
    public PerdoruesiDto regjistro(KerkesaRegjistrimi kerkesa) {
        String email = kerkesa.email().trim().toLowerCase();
        if (perdoruesiRepository.existsByEmail(email)) {
            throw new RregullException("Ky email është i regjistruar.");
        }
        Perdoruesi perdoruesi = new Perdoruesi(
                kerkesa.emri().trim(),
                kerkesa.mbiemri().trim(),
                email,
                enkriptuesi.encode(kerkesa.fjalekalimi()),
                kerkesa.telefoni().trim(),
                Pozita.valueOf(kerkesa.pozita()));
        return PerdoruesiDto.nga(perdoruesiRepository.save(perdoruesi));
    }

    public PerdoruesiDto kycu(KerkesaKycje kerkesa) {
        String email = kerkesa.email().trim().toLowerCase();
        Perdoruesi perdoruesi = perdoruesiRepository.findByEmail(email)
                .filter(p -> enkriptuesi.matches(kerkesa.fjalekalimi(), p.getFjalekalimi()))
                .orElseThrow(() -> new RregullException("Emaili ose fjalëkalimi është gabim."));
        if (perdoruesi.isBllokuar()) {
            throw new RregullException("Llogaria jote është bllokuar nga administratori.");
        }
        return PerdoruesiDto.nga(perdoruesi);
    }

    @Transactional
    public PerdoruesiDto ndryshoProfilin(Long id, KerkesaProfili kerkesa) {
        Perdoruesi perdoruesi = merrPerdoruesin(id);
        perdoruesi.ndryshoProfilin(kerkesa.telefoni().trim(), Pozita.valueOf(kerkesa.pozita()));
        return PerdoruesiDto.nga(perdoruesiRepository.save(perdoruesi));
    }

    // ----- per administratorin -----

    public List<PerdoruesiDto> teGjithe() {
        return perdoruesiRepository.findAllByOrderByEmriAsc().stream().map(PerdoruesiDto::nga).toList();
    }

    @Transactional
    public PerdoruesiDto ndryshoBllokimin(Long id, Long adminId) {
        Perdoruesi perdoruesi = merrTjetrin(id, adminId);
        perdoruesi.ndryshoBllokimin();
        return PerdoruesiDto.nga(perdoruesiRepository.save(perdoruesi));
    }

    @Transactional
    public PerdoruesiDto ndryshoRolin(Long id, Long adminId) {
        Perdoruesi perdoruesi = merrTjetrin(id, adminId);
        perdoruesi.ndryshoRolin();
        return PerdoruesiDto.nga(perdoruesiRepository.save(perdoruesi));
    }

    public long numriILojtareve() {
        return perdoruesiRepository.countByRoli(Roli.LOJTAR);
    }

    private Perdoruesi merrTjetrin(Long id, Long adminId) {
        if (id.equals(adminId)) {
            throw new RregullException("Nuk mund ta ndryshosh llogarinë tënde.");
        }
        return merrPerdoruesin(id);
    }

    public PerdoruesiDto gjej(Long id) {
        return PerdoruesiDto.nga(merrPerdoruesin(id));
    }

    public Perdoruesi merrPerdoruesin(Long id) {
        return perdoruesiRepository.findById(id)
                .orElseThrow(() -> new NukUGjetException("Përdoruesi nuk u gjet."));
    }
}
