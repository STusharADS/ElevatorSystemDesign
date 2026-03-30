package com.elevator;

import java.util.HashMap;
import java.util.Map;

public class Panel {
    private final Map<Integer, Button> buttons;

    public Panel(int minFloor, int maxFloor) {
        this.buttons = new HashMap<>();
        for (int floor = minFloor; floor <= maxFloor; floor++) {
            buttons.put(floor, new Button(floor));
        }
    }

    public void pressButton(int floor) {
        Button button = buttons.get(floor);
        if (button != null) {
            button.press();
        }
    }

    public void resetButton(int floor) {
        Button button = buttons.get(floor);
        if (button != null) {
            button.reset();
        }
    }
}
