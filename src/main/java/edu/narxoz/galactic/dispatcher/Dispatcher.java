package main.java.edu.narxoz.galactic.dispatcher;
import main.java.edu.narxoz.galactic.drones.*;
import main.java.edu.narxoz.galactic.task.*;
public class Dispatcher {
    public boolean Task(DeliveryTask task, Drone drone) {
        if (drone.getStatus() == DroneStatus.IDLE && task.getCargo().getWeightKg() <= drone.getMaxPayloadKg()) {
            task.setAssignedDrone(drone);
            task.setState(TaskState.ASSIGNED);
            drone.setStatus(DroneStatus.IN_FLIGHT);
            return true;
        }
        return false;
    }

    public void completeTask(DeliveryTask task) {
        if (task.getAssignedDrone() != null) {
            task.getAssignedDrone().setStatus(DroneStatus.IDLE);
            task.setState(TaskState.DONE);
        }
    }
}
