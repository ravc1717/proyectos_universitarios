package com.trips.model;

public class Trip {

    private Long id;
    private String origin;
    private String destination;
    private double price;
    private int durationDays;

    public Trip() {
    }

    public Trip(Long id, String origin, String destination, double price, int durationDays) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.durationDays = durationDays;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }
}