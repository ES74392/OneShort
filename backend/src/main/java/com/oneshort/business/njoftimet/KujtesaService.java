package com.oneshort.business.njoftimet;

import com.oneshort.business.ngjarjet.Ngjarja;
import com.oneshort.business.ngjarjet.ShperndaresiNgjarjeve;
import com.oneshort.business.terminet.TerminiService;
import com.oneshort.data.njoftimet.LlojiNgjarjes;
import com.oneshort.data.njoftimet.NjoftimiRepository;
import com.oneshort.data.terminet.Termini;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class KujtesaService {

    private static final int ORE_PERPARA = 3;

    private final TerminiService terminiService;
    private final NjoftimiRepository njoftimiRepository;
    private final ShperndaresiNgjarjeve shperndaresi;

    public KujtesaService(TerminiService terminiService, NjoftimiRepository njoftimiRepository,
                          ShperndaresiNgjarjeve shperndaresi) {
        this.terminiService = terminiService;
        this.njoftimiRepository = njoftimiRepository;
        this.shperndaresi = shperndaresi;
    }

    @Scheduled(fixedDelay = 600_000)
    @Transactional
    public void dergoKujtesat() {
        LocalDateTime tani = LocalDateTime.now();
        for (Termini termini : terminiService.terminetNdermjet(tani, tani.plusHours(ORE_PERPARA))) {
            boolean eshteDerguar = njoftimiRepository
                    .existsByTerminiIdAndLloji(termini.getId(), LlojiNgjarjes.KUJTESE);
            if (!eshteDerguar) {
                shperndaresi.publiko(new Ngjarja(LlojiNgjarjes.KUJTESE, termini));
            }
        }
    }
}
