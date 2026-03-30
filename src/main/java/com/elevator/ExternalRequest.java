package com.elevator;

public interface ExternalRequest {
    int getSourceFloor();
    int getDestinationFloor();
    Direction getDirection();
}
