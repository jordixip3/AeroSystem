package com.aerosystem.services;

import com.aerosystem.model.Flight;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InventoryService {
    private List<Flight> flights = new ArrayList<>();

    public InventoryService() {
        // Seed Data
        flights.add(new Flight("IB6250", "JFK", "MAD", "2025-06-01", 300, 450.00));
        flights.add(new Flight("IB6251", "MAD", "JFK", "2025-06-01", 300, 480.00));
        flights.add(new Flight("BA112", "LHR", "JFK", "2025-06-01", 250, 600.00));
        flights.add(new Flight("AF001", "CDG", "JFK", "2025-06-01", 350, 520.00));
    }

    public List<Flight> search(String from, String to) {
        return flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(from) && f.getDestination().equalsIgnoreCase(to))
                .collect(Collectors.toList());
    }

    public Optional<Flight> getFlight(String id) {
        return flights.stream().filter(f -> f.getId().equals(id)).findFirst();
    }
}
