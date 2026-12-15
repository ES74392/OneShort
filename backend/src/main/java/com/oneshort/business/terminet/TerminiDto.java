package com.oneshort.business.terminet;

import com.oneshort.data.terminet.Termini;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public record TerminiDto(Long id, String fusha, String qyteti, String adresa, LocalDateTime fillimi,
                         String formati, int kapaciteti, int vendeTeLira, BigDecimal cmimiPerLojtar,
                         String menyraPranimit, String gjendja, String shenimi,
                         Long organizatoriId, String organizatori) {

    public static TerminiDto nga(Termini t) {
        int kapaciteti = t.getFormati().getKapaciteti();
        BigDecimal cmimi = t.getFusha().getCmimiOre()
                .divide(BigDecimal.valueOf(kapaciteti), 2, RoundingMode.HALF_UP);

        return new TerminiDto(t.getId(), t.getFusha().getEmri(), t.getFusha().getQyteti(),
                t.getFusha().getAdresa(), t.getFillimi(), t.getFormati().getEmri(), kapaciteti,
                t.vendeTeLira(), cmimi, t.getMenyraPranimit().name(), t.getGjendja().name(),
                t.getShenimi(), t.getOrganizatori().getId(), t.getOrganizatori().emriIPlote());
    }
}
