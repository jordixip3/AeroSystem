package com.aerosystem.model;

import java.time.LocalDateTime;

public class Reservation {
    private String pnr; // 6 char code
    private String flightId;
    private String passengerId;
    private String status; // CONFIRMED, CANCELLED
    private LocalDateTime timestamp;

    public Reservation(String pnr, String flightId, String passengerId) {
        this.pnr = pnr;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.status = "CONFIRMED";
        this.timestamp = LocalDateTime.now();
    }

    public String getPnr() {
        return pnr;
    }

    public String getFlightId() {
        return flightId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getStatus() {
        return status;
    }
}
