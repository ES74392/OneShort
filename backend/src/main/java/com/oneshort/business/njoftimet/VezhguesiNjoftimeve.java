package com.oneshort.business.njoftimet;

import com.oneshort.business.ngjarjet.Ngjarja;
import com.oneshort.business.ngjarjet.ShperndaresiNgjarjeve;
import com.oneshort.business.ngjarjet.VezhguesiNgjarjeve;
import com.oneshort.business.pjesemarrja.PjesemarrjaService;
import com.oneshort.data.njoftimet.Njoftimi;
import com.oneshort.data.njoftimet.NjoftimiRepository;
import com.oneshort.data.terminet.Termini;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.Set;

@Component
public class VezhguesiNjoftimeve implements VezhguesiNgjarjeve {

    private final ShperndaresiNgjarjeve shperndaresi;
    private final PjesemarrjaService pjesemarrjaService;
    private final NjoftimiRepository njoftimiRepository;
    private final MesazhetENjoftimeve mesazhet;

    public VezhguesiNjoftimeve(ShperndaresiNgjarjeve shperndaresi, PjesemarrjaService pjesemarrjaService,
                               NjoftimiRepository njoftimiRepository, MesazhetENjoftimeve mesazhet) {
        this.shperndaresi = shperndaresi;
        this.pjesemarrjaService = pjesemarrjaService;
        this.njoftimiRepository = njoftimiRepository;
        this.mesazhet = mesazhet;
    }

    @PostConstruct
    public void regjistrohu() {
        shperndaresi.regjistro(this);
    }

    @Override
    public void perditeso(Ngjarja ngjarja) {
        String mesazhi = mesazhet.krijo(ngjarja);
        for (Long marresiId : gjejMarresit(ngjarja)) {
            njoftimiRepository.save(new Njoftimi(marresiId, ngjarja.termini().getId(),
                    ngjarja.lloji(), mesazhi));
        }
    }

    private Set<Long> gjejMarresit(Ngjarja ngjarja) {
        Termini termini = ngjarja.termini();
        Long organizatoriId = termini.getOrganizatori().getId();
        Set<Long> marresit = new LinkedHashSet<>();

        switch (ngjarja.lloji()) {
            case KERKESE_E_RE, LOJTAR_I_RI, LOJTARI_U_LARGUA -> marresit.add(organizatoriId);
            case KERKESA_U_PRANUA, KERKESA_U_REFUZUA, LOJTARI_MUNGOI -> marresit.add(ngjarja.lojtari().getId());
            case TERMINI_U_PLOTESUA, TERMINI_U_ANULUA -> {
                marresit.add(organizatoriId);
                marresit.addAll(pjesemarrjaService.lojtaretAktive(termini.getId()));
            }
            case KUJTESE -> {
                marresit.add(organizatoriId);
                marresit.addAll(pjesemarrjaService.lojtaretEPranuar(termini.getId()));
            }
        }
        return marresit;
    }
}
