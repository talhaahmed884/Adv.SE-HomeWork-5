package com.cpp.homeWork5.proxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SongServiceServer implements SongService {
    private static SongServiceServer server;
    private final ArrayList<Song> songsDB;

    private SongServiceServer() {
        songsDB = new ArrayList<>();
    }

    public static SongServiceServer getInstance() {
        if (server == null)
            server = new SongServiceServer();
        return server;
    }

    public void addSong(Song song) {
        songsDB.add(song);
    }

    @Override
    public Song searchById(Integer songID) {
        this.processingDelay();
        for (Song song : songsDB) {
            if (Objects.equals(song.getId(), songID)) {
                return song;
            }
        }
        throw new IllegalArgumentException("No song found with ID: " + songID);
    }

    @Override
    public List<Song> searchByTitle(String title) {
        this.processingDelay();
        ArrayList<Song> songs = new ArrayList<>();

        for (Song song : songsDB) {
            if (song.getTitle().toLowerCase().contains(title.toLowerCase())) {
                songs.add(song);
            }
        }
        return songs;
    }

    @Override
    public List<Song> searchByAlbum(String album) {
        this.processingDelay();
        ArrayList<Song> songs = new ArrayList<>();

        for (Song song : songsDB) {
            if (song.getAlbum().toLowerCase().contains(album.toLowerCase())) {
                songs.add(song);
            }
        }
        return songs;
    }

    private void processingDelay() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to process the request. Error: " + e.getMessage());
        }
    }

    protected List<Song> getSongsDB() {
        return songsDB;
    }

    protected void resetSongsDB() {
        songsDB.clear();
    }
}
