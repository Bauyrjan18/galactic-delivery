package main.java.edu.narxoz.galactic.drones;

public class HeavyDrone extends Drone {
    public HeavyDrone(String id, double maxPayload) { super(id, maxPayload); }
    public double speedKmPerMin() { return 5.0; }
}
