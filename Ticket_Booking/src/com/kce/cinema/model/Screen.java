package com.kce.cinema.model;

public class Screen {
    private int screenId;
    private int capacity;

    public Screen(int screenId, int capacity) {
        this.screenId = screenId;
        this.capacity = capacity;
    }

    public int getScreenId() { return screenId; }
    public int getCapacity() { return capacity; }
}
