package com.cpp.homeWork5.flyweight;

public class Driver {
    public static void main(String[] args) {
        Document document1 = new Document(System.getProperty("user.dir") + "/data/output.txt");
        document1.writeFile('H', CharacterColor.RED, CharacterFont.ARIAL, CharacterSize.SIZE_TWELVE);
        document1.writeFile('e', CharacterColor.RED, CharacterFont.CALIBRI, CharacterSize.SIZE_TWELVE);
        document1.writeFile('l', CharacterColor.RED, CharacterFont.CALIBRI, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('l', CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('o', CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('W', CharacterColor.BLACK, CharacterFont.VERDANA, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('o', CharacterColor.BLACK, CharacterFont.ARIAL, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('r', CharacterColor.BLACK, CharacterFont.ARIAL, CharacterSize.SIZE_TWELVE);
        document1.writeFile('l', CharacterColor.BLACK, CharacterFont.VERDANA, CharacterSize.SIZE_TWELVE);
        document1.writeFile('d', CharacterColor.BLACK, CharacterFont.CALIBRI, CharacterSize.SIZE_TWELVE);
        document1.writeFile('C', CharacterColor.BLACK, CharacterFont.CALIBRI, CharacterSize.SIZE_SIXTEEN);
        document1.writeFile('S', CharacterColor.BLACK, CharacterFont.CALIBRI, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('5', CharacterColor.RED, CharacterFont.CALIBRI, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('8', CharacterColor.RED, CharacterFont.VERDANA, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('0', CharacterColor.BLUE, CharacterFont.ARIAL, CharacterSize.SIZE_FOURTEEN);
        document1.writeFile('0', CharacterColor.BLUE, CharacterFont.VERDANA, CharacterSize.SIZE_TWELVE);

        System.out.println("After writing to the file");
        System.out.println(document1);
        System.out.println();


        System.out.println("After reading from the file");
        Document document2 = new Document(System.getProperty("user.dir") + "/data/output.txt");
        document2.readFile();
        System.out.println(document2);

    }
}
