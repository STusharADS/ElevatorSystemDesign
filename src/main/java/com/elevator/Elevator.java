package com.elevator;

import java.util.TreeSet;

public class Elevator {
    private final int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorState state;
    private final int capacity;
    private int currentLoad;
    private final TreeSet<Integer> upStops;
    private final TreeSet<Integer> downStops;
    private final Panel panel;
    private final Door door;
    private final Display display;

    public Elevator(int id, int startFloor, int minFloor, int maxFloor, int capacity) {
        this.id = id;
        this.currentFloor = startFloor;
        this.direction = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.capacity = capacity;
        this.currentLoad = 0;
        this.upStops = new TreeSet<>();
        this.downStops = new TreeSet<>();
        this.panel = new Panel(minFloor, maxFloor);
        this.door = new Door();
        this.display = new Display(startFloor, Direction.IDLE);
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorState getState() {
        return state;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentLoad() {
        return currentLoad;
    }

    public void setCurrentLoad(int currentLoad) {
        this.currentLoad = currentLoad;
    }

    public boolean isIdle() {
        return state == ElevatorState.IDLE && upStops.isEmpty() && downStops.isEmpty();
    }

    public void addInternalRequest(InternalRequest request) {
        int destination = request.getDestinationFloor();
        panel.pressButton(destination);
        addStop(destination);
    }

    public void addExternalRequest(ExternalRequest request) {
        addStop(request.getSourceFloor());
        addStop(request.getDestinationFloor());
    }

    public void move() {
        if (state == ElevatorState.DOOR_OPEN) {
            closeDoor();
            return;
        }

        if (upStops.isEmpty() && downStops.isEmpty()) {
            direction = Direction.IDLE;
            state = ElevatorState.IDLE;
            display.update(currentFloor, direction);
            return;
        }

        if (direction == Direction.IDLE) {
            if (!upStops.isEmpty() && !downStops.isEmpty()) {
                int upDistance = Math.abs(upStops.first() - currentFloor);
                int downDistance = Math.abs(downStops.last() - currentFloor);
                direction = upDistance <= downDistance ? Direction.UP : Direction.DOWN;
            } else if (!upStops.isEmpty()) {
                direction = Direction.UP;
            } else {
                direction = Direction.DOWN;
            }
        }

        state = ElevatorState.MOVING;

        if (direction == Direction.UP) {
            currentFloor++;
            Integer target = upStops.ceiling(currentFloor);
            if (target == null) {
                target = upStops.floor(currentFloor);
            }
            if (target != null && currentFloor >= target) {
                upStops.remove(target);
                panel.resetButton(target);
                openDoor();
            }
            if (upStops.isEmpty() && !downStops.isEmpty()) {
                direction = Direction.DOWN;
            }
        } else if (direction == Direction.DOWN) {
            currentFloor--;
            Integer target = downStops.floor(currentFloor);
            if (target == null) {
                target = downStops.ceiling(currentFloor);
            }
            if (target != null && currentFloor <= target) {
                downStops.remove(target);
                panel.resetButton(target);
                openDoor();
            }
            if (downStops.isEmpty() && !upStops.isEmpty()) {
                direction = Direction.UP;
            }
        }

        if (upStops.isEmpty() && downStops.isEmpty() && state != ElevatorState.DOOR_OPEN) {
            direction = Direction.IDLE;
            state = ElevatorState.IDLE;
        }

        display.update(currentFloor, direction);
    }

    public void openDoor() {
        door.open();
        state = ElevatorState.DOOR_OPEN;
        display.update(currentFloor, direction);
    }

    public void closeDoor() {
        door.close();
        if (upStops.isEmpty() && downStops.isEmpty()) {
            state = ElevatorState.IDLE;
            direction = Direction.IDLE;
        } else {
            state = ElevatorState.MOVING;
        }
        display.update(currentFloor, direction);
    }

    private void addStop(int floor) {
        if (floor > currentFloor) {
            upStops.add(floor);
            if (direction == Direction.IDLE) {
                direction = Direction.UP;
            }
        } else if (floor < currentFloor) {
            downStops.add(floor);
            if (direction == Direction.IDLE) {
                direction = Direction.DOWN;
            }
        } else {
            openDoor();
        }
        if (!upStops.isEmpty() || !downStops.isEmpty()) {
            state = ElevatorState.MOVING;
        }
    }

    @Override
    public String toString() {
        return "Elevator{" +
                "id=" + id +
                ", floor=" + currentFloor +
                ", direction=" + direction +
                ", state=" + state +
                ", load=" + currentLoad + "/" + capacity +
                '}';
    }
}
