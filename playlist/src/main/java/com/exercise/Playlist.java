package com.exercise;

import java.util.Collections;
import java.util.LinkedList;

public class Playlist{
    LinkedList<Song> playlist = new LinkedList<>();

    public void addSong(String title, String artist, int duration) {
        playlist.add(new Song(title, artist, duration));
    }

    public void playNext(String title, String artist, int duration) {
        if(playlist.size() == 0) {
            addSong(title, artist, duration);
        }
        playlist.add(1, new Song(title, artist, duration));
    }

    public boolean removeSong(String title) {
        for(int i = 0; i < playlist.size(); i++) {
            if(playlist.get(i).getTitle().equalsIgnoreCase(title)) {
                playlist.remove(i);
                return true;
            }
        }
        return false;
    }

    public void moveToTop(String title) {
        for(int i = 0; i < playlist.size(); i++) {
            if(playlist.get(i).getTitle().equalsIgnoreCase(title)) {
                playlist.addFirst(playlist.get(i));
                playlist.remove(i);
            }
        }       
    }

    public void shuffle() {
        int idx = (int)(Math.random() * (playlist.size() + 1));
        playlist.addFirst(playlist.get(idx));
        playlist.remove(idx);
    }

    public int getTotalDuration() {
        int totalDuration = 0;
        for(Song s : playlist) {
            totalDuration += s.getDurationSeconds();
        }
        return totalDuration;
    }

    private void print(LinkedList<Song> list) {
        System.out.println("PLAYLIST:");
        for(int i = 0; i < list.size(); i++) {
            System.out.println((i+1) + ". " +list.get(i));
        }
    }

    public void printPlaylist() {
        LinkedList<Song> temp = new LinkedList<>(playlist);

        Collections.sort(temp);
        print(temp);
    }

    public void printPlaylistByDuration() {
        LinkedList<Song> temp = new LinkedList<>(playlist);

        Collections.sort(temp, new ComparatorDuration());
        print(temp);
    }
}
