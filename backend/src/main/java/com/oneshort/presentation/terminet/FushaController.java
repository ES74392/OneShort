package com.oneshort.presentation.terminet;

import com.oneshort.business.terminet.FushaDto;
import com.oneshort.business.terminet.FushaService;
import com.oneshort.business.terminet.OrariDto;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/fushat")
public class FushaController {

    private final FushaService fushaService;

    public FushaController(FushaService fushaService) {
        this.fushaService = fushaService;
    }

    @GetMapping
    public List<FushaDto> fushat() {
        return fushaService.fushatAktive();
    }

    @GetMapping("/{id}/oraret")
    public List<OrariDto> oraret(@PathVariable("id") Long id,
                                 @RequestParam("data") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return fushaService.oraret(id, data);
    }
}
