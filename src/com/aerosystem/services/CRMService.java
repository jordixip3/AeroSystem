package com.aerosystem.services;

import com.aerosystem.model.Passenger;
import java.util.HashMap;
import java.util.Map;

public class CRMService {
    private Map<String, Passenger> customers = new HashMap<>();

    public CRMService() {
        // Seed Data
        customers.put("1", new Passenger("1", "Jordi", "jordi@example.com", "PLATINUM", 150000));
        customers.put("2", new Passenger("2", "Alice", "alice@example.com", "SILVER", 25000));
    }

    public Passenger getCustomer(String id) {
        return customers.get(id);
    }
}
