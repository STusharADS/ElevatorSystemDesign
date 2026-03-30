package com.elevator;

public class Button {
    private final int floor;
    private boolean pressed;

    public Button(int floor) {
        this.floor = floor;
        this.pressed = false;
    }

    public int getFloor() {
        return floor;
    }

    public boolean isPressed() {
        return pressed;
    }

    public void press() {
        this.pressed = true;
    }

    public void reset() {
        this.pressed = false;
    }
}
