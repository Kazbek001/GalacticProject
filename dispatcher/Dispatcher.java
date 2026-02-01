package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {

    public Result assignTask(DeliveryTask task, Drone drone) {
        if (task == null || drone == null) {
            return new Result(false, "Task or Drone is null");
        }
        if (drone.getStatus() != DroneStatus.IDLE) {
            return new Result(false, "Drone is not IDLE");
        }
        if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()) {
            return new Result(false, "Cargo is too heavy for this drone");
        }
        if (task.getState() != TaskState.CREATED) {
            return new Result(false, "Task is not in CREATED state");
        }

        task.setAssignedDrone(drone);
        task.setState(TaskState.ASSIGNED);
        return new Result(true, null);
    }
    public Result completeTask(DeliveryTask task) {
        if (task == null || task.getState() != TaskState.ASSIGNED || task.getAssignedDrone() == null) {
            return new Result(false, "Invalid task state for completion");
        }
        task.setState(TaskState.DONE);
        return new Result(true, null);
    }
}