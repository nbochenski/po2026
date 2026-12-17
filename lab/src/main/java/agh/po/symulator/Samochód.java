package agh.po.symulator;

public class Samochód extends Thread {
    private Silnik silnik;
    private SkrzyniaBiegów skrzynia;
    private Pozycja pozycja;

    public Samochód(Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        setDaemon(true);
        start();
    }

    public void włącz() {
        silnik.uruchom();
        notifyListeners();
    }
    public void wyłącz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        notifyListeners();
    }
    public double getAktPredkosc() {
        double A = 0.02; // stały współczynnik ze zdjęcia prowadzącego
        return silnik.getObroty() * skrzynia.getAktPrzelozenie() * A;
    }
    public Pozycja getPozycja() {
        return pozycja;
    }
    public void jedzDoCelu(Pozycja cel, double dt) {
        pozycja.move(dt, getAktPredkosc(), cel);
    }

    public void wyświetlStan() {
        System.out.println("Obroty silnika: " + silnik.getObroty());
        System.out.println("Aktualny bieg: " + skrzynia.getAktualnyBieg());
        System.out.println("Sprzęgło wciśnięte: " + skrzynia.getSprzęgło().isStanSprzęgła());
        System.out.println("Pozycja: " + pozycja.getPozycja());
        System.out.println("Aktualna prędkość: " + getAktPredkosc() + " km/h");
    }
    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegów getSkrzynia() {
        return skrzynia;
    }

    @Override
    public String toString() {
        return silnik.getProducent() + " " + silnik.getModel();
    }
    //
    private final java.util.List<SamochodListener> listeners = new java.util.ArrayList<>();
    private volatile Pozycja cel;

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.move(dt, getAktPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiększBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty(int delta) {
        silnik.zwiekszObroty(delta);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzęgło().wciśnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzęgło().zwolnij();
        notifyListeners();
    }
    private String nrRejestr = "KR 12345";

    public String getNrRejestr() {
        return nrRejestr;
    }

    public void setNrRejestr(String nrRejestr) {
        this.nrRejestr = nrRejestr;
    }

}
