package com.elevator;

public class ExternalRequestImpl implements ExternalRequest {
    private final int sourceFloor;
    private final int destinationFloor;
    private final Direction direction;

    public ExternalRequestImpl(int sourceFloor, int destinationFloor, Direction direction) {
        this.sourceFloor = sourceFloor;
        this.destinationFloor = destinationFloor;
        this.direction = direction;
    }

    @Override
    public int getSourceFloor() {
        return sourceFloor;
    }

    @Override
    public int getDestinationFloor() {
        return destinationFloor;
    }

    @Override
    public Direction getDirection() {
        return direction;
    }
}
