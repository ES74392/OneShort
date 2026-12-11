package com.oneshort.data.perdoruesit;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "perdoruesit")
public class Perdoruesi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emri;
    private String mbiemri;
    private String email;
    private String fjalekalimi;
    private String telefoni;

    @Enumerated(EnumType.STRING)
    private Pozita pozita;

    @Enumerated(EnumType.STRING)
    private Roli roli;

    protected Perdoruesi() {
    }

    public Perdoruesi(String emri, String mbiemri, String email, String fjalekalimi,
                      String telefoni, Pozita pozita) {
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.email = email;
        this.fjalekalimi = fjalekalimi;
        this.telefoni = telefoni;
        this.pozita = pozita;
        this.roli = Roli.LOJTAR;
    }

    public String emriIPlote() {
        return emri + " " + mbiemri;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFjalekalimi() {
        return fjalekalimi;
    }

    public String getTelefoni() {
        return telefoni;
    }

    public Pozita getPozita() {
        return pozita;
    }

    public Roli getRoli() {
        return roli;
    }
}
