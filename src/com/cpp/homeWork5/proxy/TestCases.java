package com.cpp.homeWork5.proxy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TestCases {
    @Test
    public void Test_Song() {
        Song song = new Song(1, "Stay", "Justin Bieber", "Stay", 141);

        Assertions.assertInstanceOf(Song.class, song);
        Assertions.assertEquals(1, song.getId());
        Assertions.assertEquals("Stay", song.getTitle());
        Assertions.assertEquals("Justin Bieber", song.getArtist());
        Assertions.assertEquals(141, song.getDuration());

        String output = "Song ID: 1, Title: Stay, Artist: Justin Bieber, Album: Stay, Duration: 141\n";
        Assertions.assertEquals(output, song.toString());
    }

    @Test
    public void Test_SongServiceSever() {
        SongServiceServer mainServer = SongServiceServer.getInstance();

        Assertions.assertInstanceOf(SongServiceServer.class, mainServer);
        Assertions.assertInstanceOf(SongService.class, mainServer);

        mainServer.addSong(new Song(1, "Stay", "Justin Bieber", "Stay", 141));
        mainServer.addSong(new Song(2, "Stay", "Post Malone", "Stay", 211));
        mainServer.addSong(new Song(3, "Hello", "Adele", "Hello", 295));
        mainServer.addSong(new Song(4, "Hello", "Lionel Richie", "Hello", 277));
        mainServer.addSong(new Song(5, "Forever", "Chris Brown", "Forever", 249));
        mainServer.addSong(new Song(6, "Forever", "Drake", "Forever", 302));
        mainServer.addSong(new Song(7, "Home", "Michael Bublé", "Home", 244));

        ArrayList<Song> songList = new ArrayList<>();
        songList.add(new Song(1, "Stay", "Justin Bieber", "Stay", 141));
        songList.add(new Song(2, "Stay", "Post Malone", "Stay", 211));
        songList.add(new Song(3, "Hello", "Adele", "Hello", 295));
        songList.add(new Song(4, "Hello", "Lionel Richie", "Hello", 277));
        songList.add(new Song(5, "Forever", "Chris Brown", "Forever", 249));
        songList.add(new Song(6, "Forever", "Drake", "Forever", 302));
        songList.add(new Song(7, "Home", "Michael Bublé", "Home", 244));

        Assertions.assertEquals(songList.size(), mainServer.getSongsDB().size());

        Assertions.assertThrows(IllegalArgumentException.class, () -> mainServer.searchById(0));
        Assertions.assertEquals(0, mainServer.searchByAlbum("123").size());
        Assertions.assertEquals(2, mainServer.searchByAlbum("Hello").size());
        Assertions.assertEquals(1, mainServer.searchByTitle("Home").size());
        Assertions.assertEquals(0, mainServer.searchByTitle("Home1").size());

        mainServer.resetSongsDB();
    }

    @Test
    public void Test_SongServiceProxy() {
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

        SongService proxy = SongServiceProxy.getInstance(mainServer);
        Assertions.assertInstanceOf(SongService.class, proxy);
        Assertions.assertInstanceOf(SongServiceProxy.class, proxy);

        Assertions.assertEquals(mainServer.searchById(2), proxy.searchById(2));
        Assertions.assertThrows(IllegalArgumentException.class, () -> proxy.searchById(0).getId());
        Assertions.assertEquals(mainServer.searchById(2), proxy.searchById(2));

        ArrayList<Song> songsByAlbum = new ArrayList<>();
        songsByAlbum.add(new Song(5, "Forever", "Chris Brown", "Forever", 249));
        songsByAlbum.add(new Song(6, "Forever", "Drake", "Forever", 302));
        Assertions.assertEquals(songsByAlbum.size(), proxy.searchByAlbum("Forever").size());

        ArrayList<Song> songsByArtist = new ArrayList<>();
        songsByArtist.add(new Song(10, "Smile", "Lily Allen", "Smile", 193));
        songsByArtist.add(new Song(9, "Smile", "Katy Perry", "Smile", 176));
        Assertions.assertEquals(songsByArtist.size(), proxy.searchByTitle("Smile").size());

        mainServer.resetSongsDB();
    }
}
