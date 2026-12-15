package com.oneshort.business.njoftimet;

import com.oneshort.data.njoftimet.Njoftimi;

import java.time.LocalDateTime;

public record NjoftimiDto(Long id, Long terminiId, String lloji, String mesazhi,
                          boolean lexuar, LocalDateTime krijuarMe) {

    static NjoftimiDto nga(Njoftimi n) {
        return new NjoftimiDto(n.getId(), n.getTerminiId(), n.getLloji().name(), n.getMesazhi(),
                n.isLexuar(), n.getKrijuarMe());
    }
}
