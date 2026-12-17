package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    //tu ustawiam pozycje poczatkowa
    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    public void aktualizujPozycję(double deltaX, double deltaY){
        this.x+= deltaX;
        this.y+= deltaY;
    }
    //musze dodac metode przeniesc(dt, V, cel) wykonujaca 1 krok w kierunku celu
    public Pozycja move(double dt, double v, Pozycja cel){
        if (cel == null){
            throw new IllegalArgumentException("cel nie moze byc null");
        }
        if(dt < 0){
            throw new IllegalArgumentException("dt nie moga byc ujemne");
        }
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double dystans = Math.hypot(dx, dy);

        if (dystans == 0.0 || v == 0.0 || dt == 0.0){
            return this;
        }

        double krok = Math.abs(v) * dt;
        double znak = Math.signum(v); // +1.0 do przodu, -1.0 do tylu

        if (znak > 0 && krok >= dystans) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += (dx / dystans) * krok * znak;
            this.y += (dy / dystans) * krok * znak;
        }
        return this;

    }
    // spr. czy samochod dotarl do celu i zatrzymuje ruch
    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        return Math.abs(this.x - inna.x) < 0.5 && Math.abs(this.y - inna.y) < 0.5;
    }

    public String getPozycja(){
        return "(" + this.x + ","+ this.y + ")";
    }
}
