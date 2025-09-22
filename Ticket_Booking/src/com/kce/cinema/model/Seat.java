package com.kce.cinema.model;

public class Seat {
    private int seatNumber;
    private boolean isBooked;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.isBooked = false;
    }

    public int getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return isBooked; }
    public void book() { this.isBooked = true; }
    public void cancel() { this.isBooked = false; }
}
