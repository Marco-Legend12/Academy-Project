package com.example.youtubeplayer.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recent_songs")
public class RecentSong {

    @PrimaryKey
    @NonNull
    public String videoId;

    public String title;
    public String channel;
    public String thumbnail;
    public long timestamp;

    public RecentSong(@NonNull String videoId, String title, String channel, String thumbnail, long timestamp) {
        this.videoId = videoId;
        this.title = title;
        this.channel = channel;
        this.thumbnail = thumbnail;
        this.timestamp = timestamp;
    }
}
