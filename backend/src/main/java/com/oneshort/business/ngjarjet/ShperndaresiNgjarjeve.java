package com.oneshort.business.ngjarjet;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ShperndaresiNgjarjeve {

    private final List<VezhguesiNgjarjeve> vezhguesit = new ArrayList<>();

    public void regjistro(VezhguesiNgjarjeve vezhguesi) {
        vezhguesit.add(vezhguesi);
    }

    public void publiko(Ngjarja ngjarja) {
        for (VezhguesiNgjarjeve vezhguesi : vezhguesit) {
            vezhguesi.perditeso(ngjarja);
        }
    }
}
