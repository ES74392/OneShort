package com.oneshort.business.pjesemarrja;

import com.oneshort.data.pjesemarrja.Pjesemarrja;

// besueshmeria eshte null per lojtaret qe s'kane luajtur ende
public record PjesemarrjaDto(Long id, Long lojtariId, String lojtari, String pozita, String gjendja,
                             String telefoni, boolean mungoi, Integer besueshmeria) {

    static PjesemarrjaDto nga(Pjesemarrja p, boolean meTelefon, Integer besueshmeria) {
        return new PjesemarrjaDto(p.getId(), p.getLojtari().getId(), p.getLojtari().emriIPlote(),
                p.getPozita().name(), p.getGjendja().name(),
                meTelefon ? p.getLojtari().getTelefoni() : null, p.isMungoi(), besueshmeria);
    }
}
