package com.elevator;

public class Door {
    private boolean open;

    public Door() {
        this.open = false;
    }

    public void open() {
        this.open = true;
    }

    public void close() {
        this.open = false;
    }

    public boolean isOpen() {
        return open;
    }
}
