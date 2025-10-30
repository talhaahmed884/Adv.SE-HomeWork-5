package com.cpp.homeWork5.flyweight;

import java.util.LinkedHashSet;

public class Character {
    private final char character;
    private final LinkedHashSet<Object> propertySet;

    public Character(char character, LinkedHashSet<Object> propertySet) {
        this.character = character;
        this.propertySet = propertySet;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(character).append(" ");
        for (Object object : propertySet) {
            stringBuilder.append(object.toString());
        }
        stringBuilder.append("\n");
        return stringBuilder.toString();
    }
}
