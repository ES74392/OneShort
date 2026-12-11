package com.oneshort.presentation.perbashket;

import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perdoruesit.PerdoruesiDto;
import com.oneshort.business.perdoruesit.PerdoruesiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class KycjaInterceptor implements HandlerInterceptor {

    private final PerdoruesiService perdoruesiService;

    public KycjaInterceptor(PerdoruesiService perdoruesiService) {
        this.perdoruesiService = perdoruesiService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        HttpSession sesioni = request.getSession(false);

        if (sesioni == null || sesioni.getAttribute(Sesioni.PERDORUESI_ID) == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // roli dhe bllokimi lexohen nga baza, qe ndryshimet e adminit te vlejne menjehere
        PerdoruesiDto perdoruesi;
        try {
            perdoruesi = perdoruesiService.gjej((Long) sesioni.getAttribute(Sesioni.PERDORUESI_ID));
        } catch (NukUGjetException e) {
            perdoruesi = null;
        }
        if (perdoruesi == null || perdoruesi.bllokuar()) {
            sesioni.invalidate();
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        boolean rrugeAdmini = request.getRequestURI().startsWith("/api/admin");
        if (rrugeAdmini && !"ADMIN".equals(perdoruesi.roli())) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }
}
