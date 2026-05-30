public enum Planet {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS  (4.869e+24, 6.0518e6),
    EARTH  (5.976e+24, 6.37814e6),
    MARS   (6.421e+23, 3.3972e6),
    JUPITER(1.9e+27,   7.1492e7),
    SATURN (5.688e+26, 6.0268e7),
    URANUS (8.686e+25, 2.5559e7),
    NEPTUNE(1.024e+26, 2.4746e7);

    private final double mass;
    private final double radius;

    private static final double G = 6.67300E-11;

    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }

    public double surfaceGravity() {
        return G * mass / (radius * radius);
    }

    public double surfaceWeight(double otherMass) {
        return otherMass * surfaceGravity();
    }

    public boolean isInnerPlanet() {
        return this == MERCURY || this == VENUS || this == EARTH || this == MARS;
    }

    public boolean isGasGiant() {
        return this == JUPITER || this == SATURN || this == URANUS || this == NEPTUNE;
    }

    public int orderFromSun() {
        return this.ordinal() + 1;
    }

    public static Planet heaviest() {
        Planet result = MERCURY;
        for (Planet p : values()) {
            if (p.mass > result.mass) result = p;
        }
        return result;
    }

    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase()
                + " (порядок от Солнца: " + orderFromSun()
                + ", " + (isGasGiant() ? "газовый гигант" : "твёрдая планета") + ")";
    }
}
