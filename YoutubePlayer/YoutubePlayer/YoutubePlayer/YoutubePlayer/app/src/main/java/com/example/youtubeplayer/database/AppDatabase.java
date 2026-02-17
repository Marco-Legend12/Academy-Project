package com.example.youtubeplayer.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.youtubeplayer.Daos.LikedSongDao;
import com.example.youtubeplayer.Daos.PlaylistDao;
import com.example.youtubeplayer.Daos.RecentSongDao;
import com.example.youtubeplayer.entities.LikedSong;
import com.example.youtubeplayer.entities.Playlist;
import com.example.youtubeplayer.entities.PlaylistSong;
import com.example.youtubeplayer.entities.RecentSong;

@Database(
        entities = {
                LikedSong.class,
                RecentSong.class,
                Playlist.class,
                PlaylistSong.class
        },
        version = 4
)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract LikedSongDao likedSongDao();
    public abstract RecentSongDao recentSongDao();
    public abstract PlaylistDao playlistDao(); // ✅ new DAO

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "music_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}

