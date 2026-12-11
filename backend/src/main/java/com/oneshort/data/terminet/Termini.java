package com.oneshort.data.terminet;

import com.oneshort.data.perdoruesit.Perdoruesi;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.time.LocalDateTime;

@Entity
@Table(name = "terminet")
public class Termini {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "organizatori_id")
    private Perdoruesi organizatori;

    @ManyToOne
    @JoinColumn(name = "fusha_id")
    private Fusha fusha;

    private LocalDateTime fillimi;

    @Enumerated(EnumType.STRING)
    private FormatiLojes formati;

    @Enumerated(EnumType.STRING)
    private MenyraPranimit menyraPranimit;

    // organizatori dhe lojtaret qe i ka gjetur vete
    private int lojtareTeSiguruar;

    // lojtaret e pranuar permes faqes
    private int lojtareTePranuar;

    private String shenimi;

    @Enumerated(EnumType.STRING)
    private GjendjaTerminit gjendja;

    @Version
    private int versioni;

    protected Termini() {
    }

    public Termini(Perdoruesi organizatori, Fusha fusha, LocalDateTime fillimi, FormatiLojes formati,
                   int lojtareTeSiguruar, MenyraPranimit menyraPranimit, String shenimi) {
        this.organizatori = organizatori;
        this.fusha = fusha;
        this.fillimi = fillimi;
        this.formati = formati;
        this.lojtareTeSiguruar = lojtareTeSiguruar;
        this.menyraPranimit = menyraPranimit;
        this.shenimi = shenimi;
        this.gjendja = GjendjaTerminit.HAPUR;
    }

    public int vendeTeLira() {
        return formati.getKapaciteti() - lojtareTeSiguruar - lojtareTePranuar;
    }

    public void shtoLojtar() {
        lojtareTePranuar++;
        if (vendeTeLira() == 0) {
            gjendja = GjendjaTerminit.PLOT;
        }
    }

    public void largoLojtar() {
        lojtareTePranuar--;
        gjendja = GjendjaTerminit.HAPUR;
    }

    public boolean eshteAktiv() {
        return gjendja == GjendjaTerminit.HAPUR || gjendja == GjendjaTerminit.PLOT;
    }

    public void setGjendja(GjendjaTerminit gjendja) {
        this.gjendja = gjendja;
    }

    public Long getId() {
        return id;
    }

    public Perdoruesi getOrganizatori() {
        return organizatori;
    }

    public Fusha getFusha() {
        return fusha;
    }

    public LocalDateTime getFillimi() {
        return fillimi;
    }

    public FormatiLojes getFormati() {
        return formati;
    }

    public MenyraPranimit getMenyraPranimit() {
        return menyraPranimit;
    }

    public String getShenimi() {
        return shenimi;
    }

    public GjendjaTerminit getGjendja() {
        return gjendja;
    }
}
