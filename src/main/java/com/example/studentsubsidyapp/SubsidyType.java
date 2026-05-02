package com.example.studentsubsidyapp;

public enum SubsidyType {
    BASIC("Basic Assistant", 50.0),
    TECHNICAL("Technical Assistant", 75.0),
    ADMINISTRATIVE("Admin Assistant", 100.0);

    private final String displayName;
    private final double hourlyRate;

    SubsidyType(String displayName, double hourlyRate) {
        this.displayName = displayName;
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public String toString() {
        return displayName; // This is what the ChoiceBox will display
    }
}
