package main.java.edu.narxoz.galactic.cargo;
public class Cargo {
    private final double weight;
    private final String description;

    public Cargo(double weight, String description) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must not bet less than 0");
        this.weight = weight;
        this.description = description;
    }

    public double getWeightKg() { return weight; }
}
