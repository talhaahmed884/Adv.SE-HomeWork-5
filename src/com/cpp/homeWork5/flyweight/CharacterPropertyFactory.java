package com.cpp.homeWork5.flyweight;

import java.util.HashMap;
import java.util.LinkedHashSet;

public class CharacterPropertyFactory {
    private static final int setSize = 3;
    private static CharacterPropertyFactory factory;
    private final HashMap<String, CharacterProperty> properties;

    private CharacterPropertyFactory() {
        properties = new HashMap<>();
    }

    public static CharacterPropertyFactory getInstance() {
        if (factory == null) {
            factory = new CharacterPropertyFactory();
        }
        return factory;
    }

    public int getCharacterPropertyCount() {
        return properties.size();
    }

    public LinkedHashSet<Object> getProperties(String colorProperty, String fontProperty, String sizeProperty) {
        LinkedHashSet<Object> set = new LinkedHashSet<>(setSize);
        set.add(this.findColorProperty(colorProperty));
        set.add(this.findFontProperty(fontProperty));
        set.add(this.findSizeProperty(sizeProperty));
        return set;
    }

    public LinkedHashSet<Object> getProperties(CharacterColor colorProperty, CharacterFont fontProperty, CharacterSize sizeProperty) {
        LinkedHashSet<Object> set = new LinkedHashSet<>();
        set.add(this.getColorProperty(colorProperty));
        set.add(this.getFontProperty(fontProperty));
        set.add(this.getSizeProperty(sizeProperty));
        return set;
    }

    private CharacterProperty findColorProperty(String colorProperty) {
        for (CharacterColor property : CharacterColor.values()) {
            if (colorProperty.equals(property.toString())) {
                return this.getColorProperty(property);
            }
        }
        throw new IllegalArgumentException("Invalid color property: " + colorProperty);
    }

    private CharacterProperty getColorProperty(CharacterColor colorProperty) {
        if (!properties.containsKey(colorProperty.toString())) {
            properties.put(colorProperty.toString(), new ColorCharacterProperty(colorProperty));
        }
        return properties.get(colorProperty.toString());
    }

    private CharacterProperty findFontProperty(String fontProperty) {
        for (CharacterFont property : CharacterFont.values()) {
            if (fontProperty.equals(property.toString())) {
                return this.getFontProperty(property);
            }
        }
        throw new IllegalArgumentException("Invalid font property: " + fontProperty);
    }

    private CharacterProperty getFontProperty(CharacterFont fontProperty) {
        if (!properties.containsKey(fontProperty.toString())) {
            properties.put(fontProperty.toString(), new FontCharacterProperty(fontProperty));
        }
        return properties.get(fontProperty.toString());
    }

    private CharacterProperty findSizeProperty(String sizeProperty) {
        for (CharacterSize property : CharacterSize.values()) {
            if (sizeProperty.equals(property.toString())) {
                return this.getSizeProperty(property);
            }
        }
        throw new IllegalArgumentException("Invalid size property: " + sizeProperty);
    }

    private CharacterProperty getSizeProperty(CharacterSize sizeProperty) {
        if (!properties.containsKey(sizeProperty.toString())) {
            properties.put(sizeProperty.toString(), new SizeCharacterProperty(sizeProperty));
        }
        return properties.get(sizeProperty.toString());
    }

    protected void resetFactory() {
        properties.clear();
    }
}
