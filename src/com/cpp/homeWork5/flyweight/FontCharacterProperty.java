package com.cpp.homeWork5.flyweight;

public class FontCharacterProperty implements CharacterProperty {
    private final CharacterFont property;

    public FontCharacterProperty(CharacterFont property) {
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
