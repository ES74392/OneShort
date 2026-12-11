package com.oneshort.presentation.perdoruesit;

import com.oneshort.business.perdoruesit.KerkesaKycje;
import com.oneshort.business.perdoruesit.KerkesaProfili;
import com.oneshort.business.perdoruesit.KerkesaRegjistrimi;
import com.oneshort.business.perdoruesit.PerdoruesiDto;
import com.oneshort.business.perdoruesit.PerdoruesiService;
import com.oneshort.presentation.perbashket.Sesioni;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequestMapping("/api/perdoruesit")
public class PerdoruesiController {

    private final PerdoruesiService perdoruesiService;

    public PerdoruesiController(PerdoruesiService perdoruesiService) {
        this.perdoruesiService = perdoruesiService;
    }

    @PostMapping("/regjistrohu")
    public PerdoruesiDto regjistrohu(@Valid @RequestBody KerkesaRegjistrimi kerkesa, HttpServletRequest request) {
        return hapSesion(perdoruesiService.regjistro(kerkesa), request);
    }

    @PostMapping("/kycu")
    public PerdoruesiDto kycu(@Valid @RequestBody KerkesaKycje kerkesa, HttpServletRequest request) {
        return hapSesion(perdoruesiService.kycu(kerkesa), request);
    }

    @PostMapping("/dil")
    public void dil(HttpSession sesioni) {
        sesioni.invalidate();
    }

    @GetMapping("/une")
    public PerdoruesiDto une(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return perdoruesiService.gjej(perdoruesiId);
    }

    @PutMapping("/une")
    public PerdoruesiDto ndryshoProfilin(@Valid @RequestBody KerkesaProfili kerkesa,
                                         @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return perdoruesiService.ndryshoProfilin(perdoruesiId, kerkesa);
    }

    private PerdoruesiDto hapSesion(PerdoruesiDto perdoruesi, HttpServletRequest request) {
        HttpSession iVjeter = request.getSession(false);
        if (iVjeter != null) {
            iVjeter.invalidate();
        }
        HttpSession sesioni = request.getSession(true);
        sesioni.setAttribute(Sesioni.PERDORUESI_ID, perdoruesi.id());
        return perdoruesi;
    }
}
