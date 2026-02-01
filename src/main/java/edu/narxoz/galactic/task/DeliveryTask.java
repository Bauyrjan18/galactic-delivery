package main.java.edu.narxoz.galactic.task;

import main.java.edu.narxoz.galactic.bodies.CelestialBody;
import main.java.edu.narxoz.galactic.cargo.Cargo;
import main.java.edu.narxoz.galactic.drones.Drone;

public class DeliveryTask {
    private final CelestialBody origin, destination;
    private final Cargo cargo;
    private TaskState state;
    private Drone assignedDrone;

    public DeliveryTask(CelestialBody origin, CelestialBody destination, Cargo cargo) {
        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        this.state = TaskState.CREATED;
    }

    public double estimateTime() {
        if (assignedDrone == null) return -1;
        return origin.distanceTo(destination) / assignedDrone.speedKmPerMin();
    }

    public Cargo getCargo() { return cargo; }
    public TaskState getState() { return state; }
    public void setState(TaskState state) { this.state = state; }
    public Drone getAssignedDrone() { return assignedDrone; }
    public void setAssignedDrone(Drone drone) { this.assignedDrone = drone; }
}
