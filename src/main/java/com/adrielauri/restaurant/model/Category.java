package com.adrielauri.restaurant.model;

public enum Category {
    ENTRANCE("Entrance"),
    MAIN_DISH("Main Dish"),
    DESSERT("Dessert"),
    DRINK("Drink");

    private final String DESCRIPTION;

    Category(String description) {
        this.DESCRIPTION = description;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }
}
