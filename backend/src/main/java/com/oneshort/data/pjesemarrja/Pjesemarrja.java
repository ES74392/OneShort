package com.oneshort.data.pjesemarrja;

import com.oneshort.data.perdoruesit.Perdoruesi;
import com.oneshort.data.perdoruesit.Pozita;
import com.oneshort.data.terminet.Termini;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "pjesemarrjet")
public class Pjesemarrja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "termini_id")
    private Termini termini;

    @ManyToOne
    @JoinColumn(name = "lojtari_id")
    private Perdoruesi lojtari;

    @Enumerated(EnumType.STRING)
    private Pozita pozita;

    @Enumerated(EnumType.STRING)
    private GjendjaPjesemarrjes gjendja;

    private LocalDateTime derguarMe;

    // e shenon organizatori pasi te perfundoje termini
    private boolean mungoi;

    protected Pjesemarrja() {
    }

    public Pjesemarrja(Termini termini, Perdoruesi lojtari) {
        this.termini = termini;
        this.lojtari = lojtari;
    }

    public void dergo(Pozita pozita, GjendjaPjesemarrjes gjendja) {
        this.pozita = pozita;
        this.gjendja = gjendja;
        this.derguarMe = LocalDateTime.now();
    }

    public void ndryshoMungesen() {
        mungoi = !mungoi;
    }

    public boolean eshteAktive() {
        return gjendja == GjendjaPjesemarrjes.NE_PRITJE || gjendja == GjendjaPjesemarrjes.PRANUAR;
    }

    public void setGjendja(GjendjaPjesemarrjes gjendja) {
        this.gjendja = gjendja;
    }

    public Long getId() {
        return id;
    }

    public Termini getTermini() {
        return termini;
    }

    public Perdoruesi getLojtari() {
        return lojtari;
    }

    public Pozita getPozita() {
        return pozita;
    }

    public GjendjaPjesemarrjes getGjendja() {
        return gjendja;
    }

    public boolean isMungoi() {
        return mungoi;
    }
}
