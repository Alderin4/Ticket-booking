package com.kce.cinema.model;

import java.util.Map;

public class ConcessionOrder {
    private int orderId;
    private Map<String, Integer> items; // item name -> quantity
    private Booking booking;

    public ConcessionOrder(int orderId, Map<String, Integer> items, Booking booking) {
        this.orderId = orderId;
        this.items = items;
        this.booking = booking;
    }

    public Map<String, Integer> getItems() { return items; }
    public Booking getBooking() { return booking; }
}
