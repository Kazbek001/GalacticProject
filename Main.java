package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.*;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.*;
import edu.narxoz.galactic.drones.*;
import edu.narxoz.galactic.task.*;

public class Main {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();
        
        // объекты
        Planet earth = new Planet("Earth", 0, 0, "Oxygen");
        SpaceStation moonStation = new SpaceStation("Moon Base", 384, 0, 1);
        Cargo cargo = new Cargo(50, "Food supplies");
        LightDrone drone = new LightDrone("Swift-1", 100);

        // задачи
        DeliveryTask task = new DeliveryTask(earth, moonStation, cargo);

        // Назначаем и завершаем
        Result assignRes = dispatcher.assignTask(task, drone);
        System.out.println("Assignment: " + assignRes.ok() + (assignRes.ok() ? "" : " Error: " + assignRes.reason()));
        
        if (assignRes.ok()) {
            System.out.println("Estimated time: " + task.estimateTime() + " min");
            Result completeRes = dispatcher.completeTask(task);
            System.out.println("Completion: " + completeRes.ok());
        }
    }
}