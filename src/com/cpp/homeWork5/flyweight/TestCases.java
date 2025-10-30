package com.cpp.homeWork5.flyweight;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;

public class TestCases {
    @Test
    public void Test_ColorCharacterProperty() {
        CharacterProperty characterProperty = new ColorCharacterProperty(CharacterColor.BLACK);
        Assertions.assertInstanceOf(ColorCharacterProperty.class, characterProperty);
        Assertions.assertInstanceOf(CharacterProperty.class, characterProperty);
        Assertions.assertEquals(CharacterColor.BLACK.toString(), characterProperty.getProperty());
    }

    @Test
    public void Test_FontCharacterProperty() {
        CharacterProperty characterProperty = new FontCharacterProperty(CharacterFont.CALIBRI);
        Assertions.assertInstanceOf(FontCharacterProperty.class, characterProperty);
        Assertions.assertInstanceOf(CharacterProperty.class, characterProperty);
        Assertions.assertEquals(CharacterFont.CALIBRI.toString(), characterProperty.getProperty());
    }

    @Test
    public void Test_SizeCharacterProperty() {
        CharacterProperty characterProperty = new SizeCharacterProperty(CharacterSize.SIZE_SIXTEEN);
        Assertions.assertInstanceOf(SizeCharacterProperty.class, characterProperty);
        Assertions.assertInstanceOf(CharacterProperty.class, characterProperty);
        Assertions.assertEquals(CharacterSize.SIZE_SIXTEEN.toString(), characterProperty.getProperty());
    }

    @Test
    public void Test_CharacterPropertyFactory() {
        CharacterPropertyFactory factory = CharacterPropertyFactory.getInstance();
        factory.resetFactory();
        Assertions.assertInstanceOf(CharacterPropertyFactory.class, factory);

        factory.getProperties(CharacterColor.BLACK, CharacterFont.ARIAL, CharacterSize.SIZE_SIXTEEN);
        Assertions.assertEquals(3, factory.getCharacterPropertyCount());

        factory.getProperties(CharacterColor.BLACK, CharacterFont.CALIBRI, CharacterSize.SIZE_FOURTEEN);
        Assertions.assertEquals(5, factory.getCharacterPropertyCount());

        LinkedHashSet<Object> set = new LinkedHashSet<>();
        set.add(CharacterColor.BLUE);
        set.add(CharacterFont.VERDANA);
        set.add(CharacterSize.SIZE_TWELVE);

        Assertions.assertEquals(set.toString().replace(",", " ,").replace("]", " ]")
                , factory.getProperties(CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_TWELVE).toString());

        Assertions.assertEquals(8, factory.getCharacterPropertyCount());

        factory.resetFactory();
    }

    @Test
    public void Test_DocumentWrite() {
        Document document1 = new Document(System.getProperty("user.dir") + "/data/test.txt");
        document1.writeFile('H', CharacterColor.RED, CharacterFont.ARIAL, CharacterSize.SIZE_TWELVE);
        document1.writeFile('e', CharacterColor.RED, CharacterFont.CALIBRI, CharacterSize.SIZE_TWELVE);
        document1.writeFile('l', CharacterColor.RED, CharacterFont.CALIBRI, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('l', CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('o', CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('W', CharacterColor.BLACK, CharacterFont.VERDANA, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('o', CharacterColor.BLACK, CharacterFont.ARIAL, CharacterSize.SIZE_SIXTEEN);

        try {
            BufferedReader reader = Files.newBufferedReader(Path.of(System.getProperty("user.dir") + "/data/test.txt"));
            StringBuilder builder = new StringBuilder();
            builder.append("File: ").append(System.getProperty("user.dir")).append("/data/test.txt").append("\n");
            builder.append("[");
            while (reader.ready()) {
                builder.append(reader.readLine());
                builder.append(System.lineSeparator());
                builder.append(", ");
            }
            builder.deleteCharAt(builder.length() - 1);
            builder.deleteCharAt(builder.length() - 1);
            builder.append("]\n\n");
            reader.close();

            Assertions.assertEquals(builder.toString(), document1.toString());
        } catch (Exception e) {
            System.out.println("Failed to read the file: " + e.getMessage());
            return;
        }

        try {
            Files.delete(Path.of(System.getProperty("user.dir") + "/data/test.txt"));
        } catch (Exception e) {
            System.out.println("Failed to delete the file. Maybe file is already deleted. Error: " + e.getMessage());
        }
    }
}
