package com.kce.cinema.model;

import java.util.List;

public class Booking {
    private int bookingId;
    private Customer customer;
    private Show show;
    private List<Seat> seats;
    private boolean paymentConfirmed;

    public Booking(int bookingId, Customer customer, Show show, List<Seat> seats) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.seats = seats;
        this.paymentConfirmed = false;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void confirmPayment() {
        this.paymentConfirmed = true;
    }

    public void cancelBooking() {
        for (Seat seat : seats) {
            seat.cancel();
        }
    }

    public boolean isPaymentConfirmed() {
        return paymentConfirmed;
    }
}
