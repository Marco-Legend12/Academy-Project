package com.example.youtubeplayer.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "liked_songs")
public class LikedSong {

    @PrimaryKey
    @NonNull
    public String videoId;

    public String title;
    public String channel;
    public String thumbnail;

    public LikedSong(@NonNull String videoId, String title, String channel, String thumbnail) {
        this.videoId = videoId;
        this.title = title;
        this.channel = channel;
        this.thumbnail = thumbnail;
    }
}
