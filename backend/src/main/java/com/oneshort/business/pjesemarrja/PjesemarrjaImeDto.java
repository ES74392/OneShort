package com.oneshort.business.pjesemarrja;

import com.oneshort.business.terminet.TerminiDto;
import com.oneshort.data.pjesemarrja.GjendjaPjesemarrjes;
import com.oneshort.data.pjesemarrja.Pjesemarrja;

public record PjesemarrjaImeDto(Long id, String gjendja, TerminiDto termini, String telefoniOrganizatorit) {

    static PjesemarrjaImeDto nga(Pjesemarrja p) {
        boolean pranuar = p.getGjendja() == GjendjaPjesemarrjes.PRANUAR;
        return new PjesemarrjaImeDto(p.getId(), p.getGjendja().name(), TerminiDto.nga(p.getTermini()),
                pranuar ? p.getTermini().getOrganizatori().getTelefoni() : null);
    }
}
