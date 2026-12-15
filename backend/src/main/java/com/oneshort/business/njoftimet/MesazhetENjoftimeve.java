package com.oneshort.business.njoftimet;

import com.oneshort.business.ngjarjet.Ngjarja;
import com.oneshort.data.terminet.Termini;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;

@Component
public class MesazhetENjoftimeve {

    private static final DateTimeFormatter FORMATI = DateTimeFormatter.ofPattern("dd.MM.yyyy 'në' HH:mm");

    public String krijo(Ngjarja ngjarja) {
        String termini = pershkruaj(ngjarja.termini());
        String lojtari = ngjarja.lojtari() == null ? "" : ngjarja.lojtari().emriIPlote();

        return switch (ngjarja.lloji()) {
            case KERKESE_E_RE -> lojtari + " kërkon të luajë në terminin tënd: " + termini + ".";
            case LOJTAR_I_RI -> lojtari + " iu bashkua terminit tënd: " + termini + ".";
            case KERKESA_U_PRANUA -> "Je pranuar në terminin: " + termini + ".";
            case KERKESA_U_REFUZUA -> "Kërkesa jote u refuzua për terminin: " + termini + ".";
            case LOJTARI_U_LARGUA -> lojtari + " u largua nga termini yt: " + termini + ".";
            case TERMINI_U_PLOTESUA -> "Ekipi u plotësua për terminin: " + termini + ".";
            case TERMINI_U_ANULUA -> "U anulua termini: " + termini + ".";
            case KUJTESE -> "Së shpejti fillon termini: " + termini + ".";
            case LOJTARI_MUNGOI -> "Organizatori të shënoi si mungesë në terminin: " + termini + ".";
        };
    }

    private String pershkruaj(Termini termini) {
        return termini.getFusha().getEmri() + ", " + termini.getFillimi().format(FORMATI);
    }
}
