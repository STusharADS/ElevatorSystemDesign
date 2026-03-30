package com.elevator;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Elevator elevator1 = new Elevator(1, 1, 1, 20, 10);
        Elevator elevator2 = new Elevator(2, 1, 1, 20, 10);
        Elevator elevator3 = new Elevator(3, 1, 1, 20, 10);

        ElevatorController controller = new ElevatorController(List.of(elevator1, elevator2, elevator3));

        controller.submitExternalRequest(new ExternalRequestImpl(1, 8, Direction.UP));
        controller.submitExternalRequest(new ExternalRequestImpl(4, 15, Direction.UP));
        controller.submitExternalRequest(new ExternalRequestImpl(12, 3, Direction.DOWN));

        controller.submitInternalRequest(1, new InternalRequestImpl(1, 10));
        controller.submitInternalRequest(2, new InternalRequestImpl(2, 6));

        for (int t = 1; t <= 20; t++) {
            controller.step();
            System.out.println("Step " + t + ":");
            for (Elevator elevator : controller.getElevators()) {
                System.out.println(elevator);
            }
            System.out.println("Pending Requests: " + controller.getPendingRequestCount());
            System.out.println();
        }
    }
}
