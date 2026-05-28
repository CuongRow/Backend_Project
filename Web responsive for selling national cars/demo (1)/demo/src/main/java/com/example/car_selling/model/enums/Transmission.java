package com.example.car_selling.model.enums;

public enum Transmission {
    AUTOMATIC("Automatic"),
    MANUAL("Manual"),
    CVT("CVT"),
    DCT("Dual-Clutch");

    private final String displayName;

    Transmission(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
