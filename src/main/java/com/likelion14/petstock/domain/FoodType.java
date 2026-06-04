package com.likelion14.petstock.domain;

public enum FoodType {
    WET("화식"),
    STEAMED("습식"),
    RAW("생식"),
    DRY("건식");

    private final String displayName;

    FoodType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}