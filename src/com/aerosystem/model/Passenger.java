package com.aerosystem.model;

public class Passenger {
    private String id;
    private String name;
    private String email;
    private String tier; // standard, silver, gold, platinum
    private int miles;

    public Passenger(String id, String name, String email, String tier, int miles) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.tier = tier;
        this.miles = miles;
    }

    public void addMiles(int m) {
        this.miles += m;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTier() {
        return tier;
    }

    public int getMiles() {
        return miles;
    }
}
