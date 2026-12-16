package com.oneshort.presentation.terminet;

import com.oneshort.business.terminet.KerkesaTermin;
import com.oneshort.business.terminet.TerminiDto;
import com.oneshort.business.terminet.TerminiService;
import com.oneshort.presentation.perbashket.Sesioni;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/terminet")
public class TerminiController {

    private final TerminiService terminiService;

    public TerminiController(TerminiService terminiService) {
        this.terminiService = terminiService;
    }

    @GetMapping
    public List<TerminiDto> kerko(
            @RequestParam(name = "qyteti", required = false) String qyteti,
            @RequestParam(name = "data", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            @RequestParam(name = "formati", required = false) String formati) {
        return terminiService.kerko(qyteti, data, formati);
    }

    @GetMapping("/{id}")
    public TerminiDto gjej(@PathVariable("id") Long id) {
        return terminiService.gjej(id);
    }

    @GetMapping("/te-miat")
    public List<TerminiDto> teMiat(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return terminiService.terminetEMia(perdoruesiId);
    }

    @PostMapping
    public TerminiDto krijo(@Valid @RequestBody KerkesaTermin kerkesa,
                            @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return terminiService.krijo(kerkesa, perdoruesiId);
    }

    @PutMapping("/{id}/anulo")
    public void anulo(@PathVariable("id") Long id,
                      @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        terminiService.anulo(id, perdoruesiId);
    }
}
