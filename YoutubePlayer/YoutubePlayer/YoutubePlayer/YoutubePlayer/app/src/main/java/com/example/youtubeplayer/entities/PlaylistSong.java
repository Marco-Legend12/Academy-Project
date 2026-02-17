package com.example.youtubeplayer.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "playlist_songs",
        foreignKeys = @ForeignKey(
                entity = Playlist.class,
                parentColumns = "id",
                childColumns = "playlistId",
                onDelete = ForeignKey.CASCADE
        )
)
public class PlaylistSong {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int playlistId;

    @NonNull
    public String videoId;

    public String title;
    public String channelTitle;
    public String thumbnailUrl;

    public PlaylistSong(int playlistId, @NonNull String videoId, String title, String channelTitle, String thumbnailUrl) {
        this.playlistId = playlistId;
        this.videoId = videoId;
        this.title = title;
        this.channelTitle = channelTitle;
        this.thumbnailUrl = thumbnailUrl;
    }

    @NonNull
    public String getVideoId() {
        return videoId;
    }

    public String getTitle() {
        return title;
    }

    public String getChannelTitle() {
        return channelTitle;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }
}
