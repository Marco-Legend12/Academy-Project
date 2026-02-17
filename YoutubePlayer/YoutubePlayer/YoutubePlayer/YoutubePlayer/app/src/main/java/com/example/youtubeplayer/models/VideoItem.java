package com.example.youtubeplayer.models;

public class VideoItem {
    public final String videoId;
    public final String title;
    public final String thumbnailUrl;

    public VideoItem(String videoId, String title, String thumbnailUrl) {
        this.videoId = videoId;
        this.title = title;
        this.thumbnailUrl = thumbnailUrl;
    }
}

