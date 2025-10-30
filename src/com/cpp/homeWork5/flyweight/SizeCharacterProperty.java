package com.cpp.homeWork5.flyweight;

public class SizeCharacterProperty implements CharacterProperty {
    private final CharacterSize property;

    public SizeCharacterProperty(CharacterSize property) {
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
