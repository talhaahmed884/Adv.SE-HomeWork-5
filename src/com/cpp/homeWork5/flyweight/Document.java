package com.cpp.homeWork5.flyweight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public class Document {
    private static final int totalWordsOnEachLine = 4;
    private final ArrayList<Character> characters;
    private final CharacterPropertyFactory propertyFactory;
    private final String filePath;

    public Document(String filePath) {
        this.characters = new ArrayList<>();
        this.propertyFactory = CharacterPropertyFactory.getInstance();
        this.filePath = filePath;
    }

    public void readFile() {
        try {
            BufferedReader reader = Files.newBufferedReader(Path.of(filePath));
            this.readFromFile(reader);
            reader.close();
        } catch (Exception e) {
            throw new IllegalArgumentException("Unable to read the file. Error: " + e.getMessage());
        }
    }

    private void readFromFile(BufferedReader reader) {
        try {
            while (reader.ready()) {
                String textLine = reader.readLine();

                if (textLine.isEmpty()) continue;

                textLine = textLine.trim();

                String[] splittedString = textLine.split(" ");

                if (splittedString.length != totalWordsOnEachLine) {
                    throw new IllegalArgumentException("Invalid file format");
                }

                LinkedHashSet<Object> propertiesSet = propertyFactory.getProperties(splittedString[1], splittedString[2],
                        splittedString[3]);

                characters.add(new Character(splittedString[0].toCharArray()[0], propertiesSet));
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Unable to read the file. Error: " + e.getMessage());
        }
    }

    public void writeFile(char character, CharacterColor colorProperty, CharacterFont fontProperty, CharacterSize sizeProperty) {
        Character newCharacter = new Character(character, propertyFactory.getProperties(colorProperty, fontProperty, sizeProperty));
        try {
            BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            writer.write(newCharacter.toString());
            writer.close();
        } catch (Exception e) {
            throw new IllegalArgumentException("Unable to write the file.");
        }
        characters.add(newCharacter);
    }

    public int getCharacterPropertyFactoryCount() {
        return this.propertyFactory.getCharacterPropertyCount();
    }

    @Override
    public String toString() {
        return "File: " + this.filePath + "\n" + this.characters.toString() + "\n\n";
    }
}
