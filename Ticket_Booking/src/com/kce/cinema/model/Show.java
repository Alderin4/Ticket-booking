package com.kce.cinema.model;

import java.util.List;

public class Show {
    private int showId;
    private Movie movie;
    private Screen screen;
    private String time;
    private List<Seat> seats;

    public Show(int showId, Movie movie, Screen screen, String time, List<Seat> seats) {
        this.showId = showId;
        this.movie = movie;
        this.screen = screen;
        this.time = time;
        this.seats = seats;
    }

    public int getShowId() { return showId; }
    public Movie getMovie() { return movie; }
    public Screen getScreen() { return screen; }
    public String getTime() { return time; }
    public List<Seat> getSeats() { return seats; }
}
