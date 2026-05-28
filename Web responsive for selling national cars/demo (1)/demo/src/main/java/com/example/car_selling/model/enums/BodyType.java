package com.example.car_selling.model.enums;

public enum BodyType {
    SEDAN("Sedan"),
    SUV("SUV"),
    HATCHBACK("Hatchback"),
    COUPE("Coupe"),
    CONVERTIBLE("Convertible"),
    WAGON("Wagon"),
    TRUCK("Truck"),
    VAN("Van"),
    CROSSOVER("Crossover"),
    SPORTS("Sports Car");

    private final String displayName;

    BodyType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
