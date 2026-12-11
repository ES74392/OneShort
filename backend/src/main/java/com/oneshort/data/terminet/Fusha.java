package com.oneshort.data.terminet;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "fushat")
public class Fusha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emri;
    private String qyteti;
    private String adresa;
    private BigDecimal cmimiOre;
    private int oraHapjes;
    private int oraMbylljes;
    private boolean aktive;

    protected Fusha() {
    }

    public Fusha(String emri, String qyteti, String adresa, BigDecimal cmimiOre,
                 int oraHapjes, int oraMbylljes) {
        this.emri = emri;
        this.qyteti = qyteti;
        this.adresa = adresa;
        this.cmimiOre = cmimiOre;
        this.oraHapjes = oraHapjes;
        this.oraMbylljes = oraMbylljes;
        this.aktive = true;
    }

    public boolean eshteEHapurNe(int ora) {
        return ora >= oraHapjes && ora < oraMbylljes;
    }

    public void ndrysho(String emri, String qyteti, String adresa, BigDecimal cmimiOre,
                        int oraHapjes, int oraMbylljes) {
        this.emri = emri;
        this.qyteti = qyteti;
        this.adresa = adresa;
        this.cmimiOre = cmimiOre;
        this.oraHapjes = oraHapjes;
        this.oraMbylljes = oraMbylljes;
    }

    public void ndryshoAktivizimin() {
        aktive = !aktive;
    }

    public Long getId() {
        return id;
    }

    public String getEmri() {
        return emri;
    }

    public String getQyteti() {
        return qyteti;
    }

    public String getAdresa() {
        return adresa;
    }

    public BigDecimal getCmimiOre() {
        return cmimiOre;
    }

    public int getOraHapjes() {
        return oraHapjes;
    }

    public int getOraMbylljes() {
        return oraMbylljes;
    }

    public boolean isAktive() {
        return aktive;
    }
}
