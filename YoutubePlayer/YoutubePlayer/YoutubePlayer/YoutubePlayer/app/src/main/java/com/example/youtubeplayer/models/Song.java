package com.example.youtubeplayer.models;

public class Song {
    private String title;
    private String artist;
    private String videoId;

    public Song(String title, String artist, String videoId) {
        this.title = title;
        this.artist = artist;
        this.videoId = videoId;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getVideoId() { return videoId; }

    public String getThumbnailUrl() {
        return "https://img.youtube.com/vi/" + videoId + "/hqdefault.jpg";
    }
}
