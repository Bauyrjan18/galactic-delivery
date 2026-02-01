package main.java.edu.narxoz.galactic.drones;

public class LightDrone extends Drone {
    public LightDrone(String id, double maxPayload) { super(id, maxPayload); }
    public double speedKmPerMin() { return 10.0; }
}