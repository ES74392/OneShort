package com.oneshort.business.ngjarjet;

import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.terminet.Termini;

public record Ngjarja(LlojiNgjarjes lloji, Termini termini, Perdoruesi lojtari) {

    public Ngjarja(LlojiNgjarjes lloji, Termini termini) {
        this(lloji, termini, null);
    }
}
