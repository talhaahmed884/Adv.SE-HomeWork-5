package com.cpp.homeWork5.flyweight;

public enum CharacterFont {
    ARIAL("Arial"),
    CALIBRI("Calibri"),
    VERDANA("Verdana");

    private final String displayName;

    CharacterFont(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }
}
