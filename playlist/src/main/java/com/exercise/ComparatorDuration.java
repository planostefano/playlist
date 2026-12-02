package com.exercise;

import java.util.Comparator;

public class ComparatorDuration implements Comparator<Song>{
    public int compare(Song s1, Song s2) {
        return Integer.compare(s2.getDurationSeconds(), s1.getDurationSeconds());
    }
}
