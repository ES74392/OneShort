package com.oneshort.business.terminet;

import com.oneshort.business.perbashket.RregullException;
import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.terminet.FormatiLojes;
import com.oneshort.data.terminet.Fusha;
import com.oneshort.data.terminet.MenyraPranimit;
import com.oneshort.data.terminet.Termini;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TerminiFactory {

    private static final int DITE_PERPARA = 30;

    public Termini krijo(KerkesaTermin kerkesa, Fusha fusha, Perdoruesi organizatori) {
        FormatiLojes formati = FormatiLojes.ngaEmri(kerkesa.formati());
        kontrolloKohen(kerkesa.fillimi(), fusha);

        if (kerkesa.lojtareTeSiguruar() >= formati.getKapaciteti()) {
            throw new RregullException("Ekipi është i plotë, nuk ke nevojë për lojtarë.");
        }
        return new Termini(organizatori, fusha, kerkesa.fillimi(), formati,
                kerkesa.lojtareTeSiguruar(), MenyraPranimit.valueOf(kerkesa.menyraPranimit()),
                kerkesa.shenimi());
    }

    private void kontrolloKohen(LocalDateTime fillimi, Fusha fusha) {
        LocalDateTime tani = LocalDateTime.now();

        if (fillimi.isBefore(tani)) {
            throw new RregullException("Koha e zgjedhur ka kaluar.");
        }
        if (fillimi.isAfter(tani.plusDays(DITE_PERPARA))) {
            throw new RregullException("Termini mund të caktohet deri në 30 ditë përpara.");
        }
        if (fillimi.getMinute() != 0 || !fusha.eshteEHapurNe(fillimi.getHour())) {
            throw new RregullException("Fusha nuk punon në këtë orë.");
        }
    }
}
