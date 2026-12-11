package com.oneshort.data.terminet;

public enum FormatiLojes {

    PESE("5v5", 10),
    GJASHTE("6v6", 12),
    SHTATE("7v7", 14);

    private final String emri;
    private final int kapaciteti;

    FormatiLojes(String emri, int kapaciteti) {
        this.emri = emri;
        this.kapaciteti = kapaciteti;
    }

    public static FormatiLojes ngaEmri(String emri) {
        for (FormatiLojes formati : values()) {
            if (formati.emri.equals(emri)) {
                return formati;
            }
        }
        throw new IllegalArgumentException("Format i panjohur: " + emri);
    }

    public String getEmri() {
        return emri;
    }

    public int getKapaciteti() {
        return kapaciteti;
    }
}
