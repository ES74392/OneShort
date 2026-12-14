package com.oneshort.data.njoftimet;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "njoftimet")
public class Njoftimi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long marresiId;
    private Long terminiId;

    @Enumerated(EnumType.STRING)
    private LlojiNgjarjes lloji;

    private String mesazhi;
    private boolean lexuar;
    private LocalDateTime krijuarMe;

    protected Njoftimi() {
    }

    public Njoftimi(Long marresiId, Long terminiId, LlojiNgjarjes lloji, String mesazhi) {
        this.marresiId = marresiId;
        this.terminiId = terminiId;
        this.lloji = lloji;
        this.mesazhi = mesazhi;
        this.krijuarMe = LocalDateTime.now();
    }

    public void lexo() {
        lexuar = true;
    }

    public Long getId() {
        return id;
    }

    public Long getMarresiId() {
        return marresiId;
    }

    public Long getTerminiId() {
        return terminiId;
    }

    public LlojiNgjarjes getLloji() {
        return lloji;
    }

    public String getMesazhi() {
        return mesazhi;
    }

    public boolean isLexuar() {
        return lexuar;
    }

    public LocalDateTime getKrijuarMe() {
        return krijuarMe;
    }
}
