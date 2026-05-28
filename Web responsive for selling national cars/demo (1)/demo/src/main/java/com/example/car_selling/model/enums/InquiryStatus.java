package com.example.car_selling.model.enums;

public enum InquiryStatus {
    PENDING("Pending"),
    REVIEWED("Reviewed"),
    RESPONDED("Responded"),
    CLOSED("Closed");

    private final String displayName;

    InquiryStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
