package com.oneshort.business.pjesemarrja;

import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.pjesemarrja.GjendjaPjesemarrjes;
import com.oneshort.data.terminet.MenyraPranimit;
import org.springframework.stereotype.Component;

@Component
public class PranimMeMiratim implements StrategjiaPranimit {

    @Override
    public MenyraPranimit menyra() {
        return MenyraPranimit.ME_MIRATIM;
    }

    @Override
    public GjendjaPjesemarrjes gjendjaFillestare() {
        return GjendjaPjesemarrjes.NE_PRITJE;
    }

    @Override
    public LlojiNgjarjes ngjarja() {
        return LlojiNgjarjes.KERKESE_E_RE;
    }
}
