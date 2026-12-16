package agh.po.symulator;

public class Samochód{
    private Silnik silnik;
    private SkrzyniaBiegów skrzynia;
    private Pozycja pozycja;

    public Samochód(Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void włącz() {
        silnik.uruchom();
    }
    public void wyłącz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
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

}
