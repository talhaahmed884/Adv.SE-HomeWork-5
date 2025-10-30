package com.cpp.homeWork5.flyweight;

public class ColorCharacterProperty implements CharacterProperty {
    private final CharacterColor property;

    public ColorCharacterProperty(CharacterColor property) {
        this.property = property;
    }

    @Override
    public String getProperty() {
        return this.property.toString();
    }

    @Override
    public String toString() {
        return this.property.toString() + " ";
    }
}
