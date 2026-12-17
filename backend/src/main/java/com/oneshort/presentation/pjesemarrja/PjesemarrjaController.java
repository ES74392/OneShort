package com.oneshort.presentation.pjesemarrja;

import com.oneshort.business.pjesemarrja.KerkesaPjesemarrje;
import com.oneshort.business.pjesemarrja.PjesemarrjaDto;
import com.oneshort.business.pjesemarrja.PjesemarrjaImeDto;
import com.oneshort.business.pjesemarrja.PjesemarrjaService;
import com.oneshort.business.pjesemarrja.ProfiliDto;
import com.oneshort.presentation.perbashket.Sesioni;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.util.List;

@RestController
@RequestMapping("/api/pjesemarrjet")
public class PjesemarrjaController {

    private final PjesemarrjaService pjesemarrjaService;

    public PjesemarrjaController(PjesemarrjaService pjesemarrjaService) {
        this.pjesemarrjaService = pjesemarrjaService;
    }

    @PostMapping
    public PjesemarrjaDto dergoKerkese(@Valid @RequestBody KerkesaPjesemarrje kerkesa,
                                       @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return pjesemarrjaService.dergoKerkese(kerkesa, perdoruesiId);
    }

    @GetMapping("/termini/{terminiId}")
    public List<PjesemarrjaDto> listaETerminit(@PathVariable("terminiId") Long terminiId,
                                               @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return pjesemarrjaService.listaETerminit(terminiId, perdoruesiId);
    }

    @GetMapping("/te-miat")
    public List<PjesemarrjaImeDto> teMiat(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return pjesemarrjaService.teMiat(perdoruesiId);
    }

    @GetMapping("/profili/{lojtariId}")
    public ProfiliDto profili(@PathVariable("lojtariId") Long lojtariId) {
        return pjesemarrjaService.profili(lojtariId);
    }

    @PutMapping("/{id}/mungesa")
    public void ndryshoMungesen(@PathVariable("id") Long id,
                                @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        pjesemarrjaService.ndryshoMungesen(id, perdoruesiId);
    }

    @PutMapping("/{id}/prano")
    public void prano(@PathVariable("id") Long id,
                      @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        pjesemarrjaService.prano(id, perdoruesiId);
    }

    @PutMapping("/{id}/refuzo")
    public void refuzo(@PathVariable("id") Long id,
                       @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        pjesemarrjaService.refuzo(id, perdoruesiId);
    }

    @PutMapping("/{id}/largohu")
    public void largohu(@PathVariable("id") Long id,
                        @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        pjesemarrjaService.largohu(id, perdoruesiId);
    }
}
