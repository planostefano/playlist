package com.exercise;

public class Song implements Comparable<Song>{
    private String title;
    private String artist;
    private int durationSeconds;
    private Song next;

    public Song(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public Song getNext() {
        return next;
    }
    
    @Override
    public String toString() {
        int secondi = durationSeconds % 60;
        return artist + " - " + title + "(" + ((durationSeconds-secondi) / 60) + ":" + secondi + ")";
    }

    @Override
    public int compareTo(Song s) {
        return title.compareTo(s.getTitle());
    }
}