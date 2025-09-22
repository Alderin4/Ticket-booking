package com.kce.cinema.service;

import com.kce.cinema.model.*;

import java.util.*;

public class ShowService {
    private List<Show> shows = new ArrayList<>();
    private static int showCounter = 1;

    public Show scheduleShow(Movie movie, Screen screen, String time) {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= screen.getCapacity(); i++) {
            seats.add(new Seat(i));
        }

        Show show = new Show(showCounter++, movie, screen, time, seats);
        shows.add(show);
        return show;
    }

    public List<Show> getAllShows() {
        return shows;
    }

    public void displayAvailability() {
        for (Show show : shows) {
            System.out.println("Show ID: " + show.getShowId() +
                               ", Movie: " + show.getMovie().getTitle() +
                               ", Time: " + show.getTime());
            System.out.print("Available Seats: ");
            for (Seat seat : show.getSeats()) {
                if (!seat.isBooked()) {
                    System.out.print(seat.getSeatNumber() + " ");
                }
            }
            System.out.println("\n--------------------------");
        }
    }

    public Show getShowById(int showId) {
        for (Show show : shows) {
            if (show.getShowId() == showId) {
                return show;
            }
        }
        return null;
    }
}
