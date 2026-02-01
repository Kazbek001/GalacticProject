package edu.narxoz.galactic.drones;
public class LightDrone extends Drone {
    public LightDrone(String id, double maxPayloadKg) { super(id, maxPayloadKg); }
    @Override public double speedKmPerMin() { return 2.0; } // Быстрее
}