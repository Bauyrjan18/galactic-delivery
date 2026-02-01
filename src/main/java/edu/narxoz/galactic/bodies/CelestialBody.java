package main.java.edu.narxoz.galactic.bodies;
public abstract class CelestialBody {
    private final String name;
    private final double x, y;

    protected CelestialBody(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public double distanceTo(CelestialBody other) {
        return Math.sqrt(Math.pow(other.x - this.x, 2) + Math.pow(other.y - this.y, 2));
    }
    public String getName() { return name; }
}
