package com.elevator;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ElevatorController {
    private final List<Elevator> elevators;
    private final Queue<ExternalRequest> pendingRequests;

    public ElevatorController(List<Elevator> elevators) {
        this.elevators = new ArrayList<>(elevators);
        this.pendingRequests = new LinkedList<>();
    }

    public void submitExternalRequest(ExternalRequest request) {
        pendingRequests.offer(request);
        assignElevator();
    }

    public void submitInternalRequest(int elevatorId, InternalRequest request) {
        Elevator elevator = findElevatorById(elevatorId);
        if (elevator != null) {
            elevator.addInternalRequest(request);
        }
    }

    public void assignElevator() {
        int pendingCount = pendingRequests.size();
        for (int i = 0; i < pendingCount; i++) {
            ExternalRequest request = pendingRequests.poll();
            if (request == null) {
                continue;
            }
            Elevator chosen = chooseBestElevator(request);
            if (chosen == null) {
                pendingRequests.offer(request);
            } else {
                chosen.addExternalRequest(request);
            }
        }
    }

    public void step() {
        assignElevator();
        for (Elevator elevator : elevators) {
            elevator.move();
        }
    }

    public List<Elevator> getElevators() {
        return new ArrayList<>(elevators);
    }

    public int getPendingRequestCount() {
        return pendingRequests.size();
    }

    private Elevator findElevatorById(int elevatorId) {
        for (Elevator elevator : elevators) {
            if (elevator.getId() == elevatorId) {
                return elevator;
            }
        }
        return null;
    }

    private Elevator chooseBestElevator(ExternalRequest request) {
        Elevator best = null;
        int bestScore = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            int score = scoreElevator(elevator, request);
            if (score < bestScore) {
                bestScore = score;
                best = elevator;
            }
        }

        return best;
    }

    private int scoreElevator(Elevator elevator, ExternalRequest request) {
        int distance = Math.abs(elevator.getCurrentFloor() - request.getSourceFloor());

        if (elevator.isIdle()) {
            return distance;
        }

        if (elevator.getDirection() == request.getDirection()) {
            if (request.getDirection() == Direction.UP && elevator.getCurrentFloor() <= request.getSourceFloor()) {
                return distance + 2;
            }
            if (request.getDirection() == Direction.DOWN && elevator.getCurrentFloor() >= request.getSourceFloor()) {
                return distance + 2;
            }
        }

        return distance + 20;
    }
}
