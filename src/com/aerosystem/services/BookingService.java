package com.aerosystem.services;

import com.aerosystem.model.Flight;
import com.aerosystem.model.Reservation;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class BookingService {
    private InventoryService inventory;
    private CRMService crm;
    private List<Reservation> reservations = new ArrayList<>();
    private Random rand = new Random();

    public BookingService(InventoryService inventory, CRMService crm) {
        this.inventory = inventory;
        this.crm = crm;
    }

    public synchronized Reservation createBooking(String flightId, String passengerId) {
        Optional<Flight> flightOpt = inventory.getFlight(flightId);
        if (!flightOpt.isPresent()) {
            throw new RuntimeException("Flight not found: " + flightId);
        }

        Flight flight = flightOpt.get();
        if (!flight.bookSeat()) {
            throw new RuntimeException("Flight full: " + flightId);
        }

        // Generate PNR
        String pnr = generatePNR();
        Reservation res = new Reservation(pnr, flightId, passengerId);
        reservations.add(res);

        System.out.println("Booking Created: " + pnr + " for Pax: " + passengerId);
        return res;
    }

    private String generatePNR() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}
