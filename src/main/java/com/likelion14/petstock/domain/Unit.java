package com.likelion14.petstock.domain;

public enum Unit {
    G("g"),
    ML("ml"),
    EA("개"),
    PACK("봉");

    private final String displayName;

    Unit(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}