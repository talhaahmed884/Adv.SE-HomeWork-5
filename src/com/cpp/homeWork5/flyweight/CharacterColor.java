package com.cpp.homeWork5.flyweight;

public enum CharacterColor {
    RED("Red"),
    BLUE("Blue"),
    BLACK("Black");

    private final String displayName;

    CharacterColor(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return this.displayName;
    }
}
