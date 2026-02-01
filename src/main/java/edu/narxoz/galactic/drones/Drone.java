package main.java.edu.narxoz.galactic.drones;

public abstract class Drone {
    private final String id;
    private final double maxPayloadKg;
    private DroneStatus status;

    protected Drone(String id, double maxPayloadKg) {
        this.id = id;
        this.maxPayloadKg = maxPayloadKg;
        this.status = DroneStatus.IDLE;
    }

    public abstract double speedKmPerMin();

    public String getId() {
        return id;
    }

    public double getMaxPayloadKg() {
        return maxPayloadKg;
    }

    public DroneStatus getStatus() {
        return status;
    }

    public void setStatus(DroneStatus status) {
        this.status = status;
    }

}