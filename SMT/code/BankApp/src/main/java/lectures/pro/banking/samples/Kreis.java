package lectures.pro.banking.samples;

import lectures.pro.banking.interfaces.Geo;

public class Kreis implements Geo {
    private double radius;
    private final double PI = 3.14;

    public Kreis(double radius) {
        this.radius = radius;
    }

    @Override
    public double getFlaeche() {
        return PI * radius * radius;
    }
}
