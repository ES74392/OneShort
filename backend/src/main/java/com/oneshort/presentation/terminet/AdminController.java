package com.oneshort.presentation.terminet;

import com.oneshort.business.terminet.FushaDto;
import com.oneshort.business.terminet.FushaService;
import com.oneshort.business.terminet.KerkesaFushe;
import com.oneshort.business.terminet.StatistikatDto;
import com.oneshort.business.terminet.StatistikatService;
import com.oneshort.business.terminet.TerminiDto;
import com.oneshort.business.terminet.TerminiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final FushaService fushaService;
    private final TerminiService terminiService;
    private final StatistikatService statistikatService;

    public AdminController(FushaService fushaService, TerminiService terminiService,
                           StatistikatService statistikatService) {
        this.fushaService = fushaService;
        this.terminiService = terminiService;
        this.statistikatService = statistikatService;
    }

    @GetMapping("/statistikat")
    public StatistikatDto statistikat() {
        return statistikatService.statistikat();
    }

    @GetMapping("/fushat")
    public List<FushaDto> fushat() {
        return fushaService.teGjitha();
    }

    @PostMapping("/fushat")
    public FushaDto shtoFushe(@Valid @RequestBody KerkesaFushe kerkesa) {
        return fushaService.shto(kerkesa);
    }

    @PutMapping("/fushat/{id}")
    public FushaDto ndryshoFushen(@PathVariable("id") Long id, @Valid @RequestBody KerkesaFushe kerkesa) {
        return fushaService.ndrysho(id, kerkesa);
    }

    @PutMapping("/fushat/{id}/aktivizimi")
    public void ndryshoAktivizimin(@PathVariable("id") Long id) {
        fushaService.ndryshoAktivizimin(id);
    }

    @GetMapping("/terminet")
    public List<TerminiDto> terminet() {
        return terminiService.teGjitha();
    }

    @PutMapping("/terminet/{id}/anulo")
    public void anulo(@PathVariable("id") Long id) {
        terminiService.anuloNgaAdmini(id);
    }
}
