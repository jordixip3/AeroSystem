package com.aerosystem.model;

public class Flight {
    private String id;
    private String origin;
    private String destination;
    private String date; // YYYY-MM-DD
    private int totalSeats;
    private int bookedSeats;
    private double price;

    public Flight(String id, String origin, String destination, String date, int totalSeats, double price) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
        this.price = price;
    }

    public boolean bookSeat() {
        if (bookedSeats < totalSeats) {
            bookedSeats++;
            return true;
        }
        return false;
    }

    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getDate() {
        return date;
    }

    public double getPrice() {
        return price;
    }
}
