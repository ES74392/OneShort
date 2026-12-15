package com.oneshort.business.terminet;

import com.oneshort.data.terminet.Fusha;

import java.math.BigDecimal;

public record FushaDto(Long id, String emri, String qyteti, String adresa, BigDecimal cmimiOre,
                       int oraHapjes, int oraMbylljes, boolean aktive) {

    static FushaDto nga(Fusha f) {
        return new FushaDto(f.getId(), f.getEmri(), f.getQyteti(), f.getAdresa(), f.getCmimiOre(),
                f.getOraHapjes(), f.getOraMbylljes(), f.isAktive());
    }
}
