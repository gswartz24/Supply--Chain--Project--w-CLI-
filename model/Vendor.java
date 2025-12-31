package com.portfolio.scm.model;

public class Vendor {
    private final String id;
    private final String name;
    private final double rating;

    public Vendor(String id, String name, double rating) {
        this.id = id;
        this.name = name;
        this.rating = rating;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getRating() { return rating; }
}