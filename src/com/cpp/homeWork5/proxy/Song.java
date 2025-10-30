package com.cpp.homeWork5.proxy;

public record Song(Integer id, String title, String artist, String album, int duration) {

    @Override
    public String toString() {
        return "Song ID: " + id + ", Title: " + title + ", Artist: " + artist + ", Album: " + album + ", Duration: " + duration + "\n";
    }
}
