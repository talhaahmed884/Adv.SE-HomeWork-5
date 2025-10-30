package com.cpp.homeWork5.flyweight;

public enum CharacterSize {
    SIZE_TWELVE("12"),
    SIZE_FOURTEEN("14"),
    SIZE_SIXTEEN("16");

    private final String displayName;

    CharacterSize(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }
}
