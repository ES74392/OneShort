package com.oneshort.business.pjesemarrja;

import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.pjesemarrja.GjendjaPjesemarrjes;
import com.oneshort.data.terminet.MenyraPranimit;
import org.springframework.stereotype.Component;

@Component
public class PranimAutomatik implements StrategjiaPranimit {

    @Override
    public MenyraPranimit menyra() {
        return MenyraPranimit.AUTOMATIK;
    }

    @Override
    public GjendjaPjesemarrjes gjendjaFillestare() {
        return GjendjaPjesemarrjes.PRANUAR;
    }

    @Override
    public LlojiNgjarjes ngjarja() {
        return LlojiNgjarjes.LOJTAR_I_RI;
    }
}
