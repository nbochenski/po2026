package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Sprzęgło sprzęgło = new Sprzęgło("Kia", "Standard");
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("Kia", "Manualna 6", 6, sprzęgło);
        Silnik silnik = new Silnik("Kia", "Stinger", 6500);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochód auto = new Samochód(silnik, skrzynia, pozycja);

        auto.włącz();
        silnik.zwiekszObroty(1800); // np. 2000 obr/min

        sprzęgło.wciśnij();
        skrzynia.zwiększBieg();
        sprzęgło.zwolnij();

        Pozycja cel = new Pozycja(10.0, 0.0);
        double dt = 0.1; // 100 ms

        auto.jedzDoCelu(cel, dt);
        auto.wyświetlStan();

        // Sprawdzenie wyjątku przy zmianie biegu bez wciśniętego sprzęgła
        try {
            skrzynia.zwiększBieg();
        } catch (IllegalStateException e) {
            System.out.println("Złapano oczekiwany wyjątek: " + e.getMessage());
        }

        auto.wyłącz();
        auto.wyświetlStan();
    }
}
