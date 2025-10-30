package com.cpp.homeWork5.proxy;

public class Driver {
    public static void main(String[] args) {
        SongServiceServer mainServer = SongServiceServer.getInstance();
        mainServer.addSong(new Song(1, "Stay", "Justin Bieber", "Stay", 141));
        mainServer.addSong(new Song(2, "Stay", "Post Malone", "Stay", 211));
        mainServer.addSong(new Song(3, "Hello", "Adele", "Hello", 295));
        mainServer.addSong(new Song(4, "Hello", "Lionel Richie", "Hello", 277));
        mainServer.addSong(new Song(5, "Forever", "Chris Brown", "Forever", 249));
        mainServer.addSong(new Song(6, "Forever", "Drake", "Forever", 302));
        mainServer.addSong(new Song(7, "Home", "Michael Bublé", "Home", 244));
        mainServer.addSong(new Song(8, "Home", "Phillip Phillips", "Home", 228));
        mainServer.addSong(new Song(9, "Smile", "Katy Perry", "Smile", 176));
        mainServer.addSong(new Song(10, "Smile", "Lily Allen", "Smile", 193));
        mainServer.addSong(new Song(1, "Blinding Lights", "The Weeknd", "After Hours", 200));
        mainServer.addSong(new Song(2, "Save Your Tears", "The Weeknd", "After Hours", 215));
        mainServer.addSong(new Song(3, "In Your Eyes", "The Weeknd", "After Hours", 240));
        mainServer.addSong(new Song(4, "Rolling in the Deep", "Adele", "21", 228));
        mainServer.addSong(new Song(5, "Someone Like You", "Adele", "21", 285));
        mainServer.addSong(new Song(6, "Set Fire to the Rain", "Adele", "21", 242));
        mainServer.addSong(new Song(7, "Levitating", "Dua Lipa", "Future Nostalgia", 203));
        mainServer.addSong(new Song(8, "Don’t Start Now", "Dua Lipa", "Future Nostalgia", 183));
        mainServer.addSong(new Song(9, "Hallucinate", "Dua Lipa", "Future Nostalgia", 180));
        mainServer.addSong(new Song(10, "As It Was", "Harry Styles", "Harry’s House", 167));
        mainServer.addSong(new Song(11, "Late Night Talking", "Harry Styles", "Harry’s House", 168));
        mainServer.addSong(new Song(12, "Music For a Sushi Restaurant", "Harry Styles", "Harry’s House", 176));
        mainServer.addSong(new Song(13, "Blank Space", "Taylor Swift", "1989", 231));
        mainServer.addSong(new Song(14, "Style", "Taylor Swift", "1989", 231));
        mainServer.addSong(new Song(15, "Out of the Woods", "Taylor Swift", "1989", 235));

        SongService songProxy = SongServiceProxy.getInstance(mainServer);

        System.out.println("Finding song with ID: 5");
        System.out.println(songProxy.searchById(5));

        System.out.println("Finding song with ID: 14");
        System.out.println(songProxy.searchById(14));

        System.out.println("Finding song with Title: Hello");
        System.out.println(songProxy.searchByTitle("Hello"));
        System.out.println();

        System.out.println("Finding song with ID: 5");
        System.out.println(songProxy.searchById(5));

        System.out.println("Finding song with Album: Harry Styles");
        System.out.println(songProxy.searchByAlbum("Harry’s House"));

        System.out.println("Finding song with Title: Hello");
        System.out.println(songProxy.searchByTitle("Hello"));
        System.out.println();

        System.out.println("Finding song with ID: 0");
        System.out.println(songProxy.searchById(0));

    }
}
