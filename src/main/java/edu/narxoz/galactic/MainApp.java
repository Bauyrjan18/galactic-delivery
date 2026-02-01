package main.java.edu.narxoz.galactic;
import main.java.edu.narxoz.galactic.bodies.*;
import main.java.edu.narxoz.galactic.cargo.Cargo;
import main.java.edu.narxoz.galactic.dispatcher.Dispatcher;
import main.java.edu.narxoz.galactic.drones.*;
import main.java.edu.narxoz.galactic.task.DeliveryTask;
public class MainApp {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();
        Planet mars = new Planet("Mars", 0, 0, "CO2");
        SpaceStation station = new SpaceStation("Alpha", 300, 400, 5);
        Cargo heavyCargo = new Cargo(500, "Mining Equipment");

        LightDrone light = new LightDrone("L-1", 100);
        HeavyDrone heavy = new HeavyDrone("H-1", 1000);
        DeliveryTask task = new DeliveryTask(mars, station, heavyCargo);

        System.out.println("Galactic Delivery Service:");


        boolean res1 = dispatcher.Task(task, light);
        System.out.print("1. Assign 500kg to LightDrone (cap 100kg): ");
        if (res1) {
            System.out.println("Success");
        } else {
            System.out.println("Failed (Overweight)");
        }

        boolean res2 = dispatcher.Task(task, heavy);
        System.out.print("2. Assign 500kg to HeavyDrone (cap 1000kg): ");
        if (res2) {
            System.out.println("Success");
        } else {
            System.out.println("Failed");
        }


        double time = task.estimateTime();
        System.out.println("3. Estimated time: " + time + " min");


        dispatcher.completeTask(task);
        System.out.println("4. Task completed.");
        System.out.println("   Final Task State: " + task.getState());
        System.out.println("   Final Drone Status: " + heavy.getStatus());
    }
}