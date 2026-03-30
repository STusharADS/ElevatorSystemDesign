package com.elevator;

public class InternalRequestImpl implements InternalRequest {
    private final int elevatorId;
    private final int destinationFloor;

    public InternalRequestImpl(int elevatorId, int destinationFloor) {
        this.elevatorId = elevatorId;
        this.destinationFloor = destinationFloor;
    }

    @Override
    public int getElevatorId() {
        return elevatorId;
    }

    @Override
    public int getDestinationFloor() {
        return destinationFloor;
    }
}
