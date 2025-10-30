package com.cpp.homeWork5.proxy;

import java.util.HashMap;
import java.util.List;

public class SongServiceProxy implements SongService {
    private static SongServiceProxy songServiceProxy;
    private final SongService songsServer;
    private final HashMap<Integer, Song> songsByID;
    private final HashMap<String, List<Song>> songsByTitle;
    private final HashMap<String, List<Song>> songsByAlbum;

    private SongServiceProxy(SongServiceServer songsServer) {
        this.songsServer = songsServer;
        songsByID = new HashMap<>();
        songsByTitle = new HashMap<>();
        songsByAlbum = new HashMap<>();
    }

    public static SongServiceProxy getInstance(SongServiceServer songsServer) {
        if (songServiceProxy == null)
            songServiceProxy = new SongServiceProxy(songsServer);
        return songServiceProxy;
    }

    @Override
    public Song searchById(Integer songID) {
        if (songsByID.containsKey(songID))
            return songsByID.get(songID);

        Song song = songsServer.searchById(songID);
        songsByID.put(songID, song);
        return song;
    }

    @Override
    public List<Song> searchByTitle(String title) {
        if (songsByTitle.containsKey(title))
            return songsByTitle.get(title);

        List<Song> songs = songsServer.searchByTitle(title);
        songsByTitle.put(title, songs);
        return songs;
    }

    @Override
    public List<Song> searchByAlbum(String album) {
        if (songsByAlbum.containsKey(album))
            return songsByAlbum.get(album);

        List<Song> songs = songsServer.searchByAlbum(album);
        songsByAlbum.put(album, songs);
        return songs;
    }
}
