package com.oneshort.business.pjesemarrja;

import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.pjesemarrja.GjendjaPjesemarrjes;
import com.oneshort.data.terminet.MenyraPranimit;

public interface StrategjiaPranimit {

    MenyraPranimit menyra();

    GjendjaPjesemarrjes gjendjaFillestare();

    LlojiNgjarjes ngjarja();
}
