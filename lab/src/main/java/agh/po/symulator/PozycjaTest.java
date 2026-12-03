package agh.po.symulator;
import org.junit.Test;
import static org.junit.Assert.*;

class PozycjaTest {
    @Test
    void testMoveDodatnieWartosciINiePrzeskakujeCelu() {
        Pozycja p = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(6.0, 0.0);

        // 1. krok: dt = 0.1, v = 40.0 -> przesunięcie o 4.0
        p.move(0.1, 40.0, cel);
        assertEquals(4.0, p.getX(), 1e-6);

        // 2. krok: krok (4.0) > pozostały dystans (2.0) -> zatrzymuje się na celu (6.0, 0.0)
        p.move(0.1, 40.0, cel);
        assertEquals(6.0, p.getX(), 1e-6);
        assertEquals(0.0, p.getY(), 1e-6);
    }

    @Test
    void testMoveUjemnaPredkoscJazdaDoTylu() {
        Pozycja p = new Pozycja(10.0, 0.0);
        Pozycja cel = new Pozycja(20.0, 0.0);

        // v < 0 -> cofa się w przeciwną stronę niż cel
        p.move(0.1, -30.0, cel);
        assertEquals(7.0, p.getX(), 1e-6);
        assertEquals(0.0, p.getY(), 1e-6);
    }

    @Test
    void testMoveZeroNullOrazUjemneDt() {
        Pozycja p = new Pozycja(2.0, 3.0);
        Pozycja cel = new Pozycja(10.0, 10.0);

        // v = 0 -> brak ruchu
        p.move(0.1, 0.0, cel);
        assertEquals(2.0, p.getX(), 1e-6);
        assertEquals(3.0, p.getY(), 1e-6);

        // cel == null -> wyjątek
        assertThrows(IllegalArgumentException.class, () -> p.move(0.1, 10.0, null));

        // dt < 0 -> wyjątek
        assertThrows(IllegalArgumentException.class, () -> p.move(-0.1, 10.0, cel));
    }

}