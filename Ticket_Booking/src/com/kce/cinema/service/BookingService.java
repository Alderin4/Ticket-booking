package com.kce.cinema.service;

import com.kce.cinema.model.*;
import com.kce.cinema.exception.BookingException;

import java.util.*;

public class BookingService {
    private static int bookingCounter = 1000;
    private List<Booking> bookings = new ArrayList<>();

    public Booking createBooking(Customer customer, Show show, List<Integer> seatNumbers) throws BookingException {
        List<Seat> selectedSeats = new ArrayList<>();

        for (int seatNum : seatNumbers) {
            Seat seat = show.getSeats().get(seatNum - 1); // assuming seatNumber starts from 1
            if (seat.isBooked()) {
                throw new BookingException("Seat " + seatNum + " is already booked.");
            }
            selectedSeats.add(seat);
        }

        for (Seat seat : selectedSeats) {
            seat.book();
        }

        Booking booking = new Booking(++bookingCounter, customer, show, selectedSeats);
        bookings.add(booking);
        return booking;
    }

    public void confirmPayment(Booking booking) {
        booking.confirmPayment();
    }

    public void cancelBooking(Booking booking) {
        booking.cancelBooking();
        bookings.remove(booking);
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
}
