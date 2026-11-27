package com.adrielauri.restaurant.model;

public enum Availability {
    AVAILABLE("Available"),
    UNAVAILABLE("Unavailable");

    private final String DESCRIPTION;

    Availability(String description) {
        this.DESCRIPTION = description;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }
}
