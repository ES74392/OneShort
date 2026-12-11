package com.oneshort.business.perdoruesit;

import com.oneshort.data.perdoruesit.Perdoruesi;

public record PerdoruesiDto(Long id, String emri, String email, String telefoni, String pozita,
                            String roli, boolean bllokuar) {

    static PerdoruesiDto nga(Perdoruesi p) {
        return new PerdoruesiDto(p.getId(), p.emriIPlote(), p.getEmail(), p.getTelefoni(),
                p.getPozita().name(), p.getRoli().name(), p.isBllokuar());
    }
}
