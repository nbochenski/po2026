package agh.po.symulatorgui;

import agh.po.symulator.Silnik;

public enum RodzajSilnika {
    NISSAN_GTR("2.6 Twin-Turbo (RB26DETT - 8000 obr.)", "Nissan", "2.6 Twin-Turbo", 8000),
    LEXUS_LFA("4.8 V10 (1LR-GUE - 9000 obr.)", "Lexus", "4.8 V10", 9000),
    HONDA_NSX("3.2 V6 VTEC (C32B - 8000 obr.)", "Honda", "3.2 V6 VTEC", 8000);

    private final String opis;
    private final String producent;
    private final String model;
    private final int maxObroty;

    RodzajSilnika(String opis, String producent, String model, int maxObroty) {
        this.opis = opis;
        this.producent = producent;
        this.model = model;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik(producent, model, maxObroty);
    }

    @Override
    public String toString() {
        return opis;
    }
}
