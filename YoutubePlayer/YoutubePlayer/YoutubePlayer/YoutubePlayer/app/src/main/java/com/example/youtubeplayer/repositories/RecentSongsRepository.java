package com.example.youtubeplayer.repositories;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.Daos.RecentSongDao;
import com.example.youtubeplayer.database.AppDatabase;
import com.example.youtubeplayer.entities.RecentSong;
import com.example.youtubeplayer.models.MusicItem;

import java.util.List;
import java.util.concurrent.Executors;

public class RecentSongsRepository {

    private final RecentSongDao dao;

    public RecentSongsRepository(Context context) {
        dao = AppDatabase.getInstance(context).recentSongDao();
    }

    public LiveData<List<RecentSong>> getAllRecentSongs() {
        return dao.getAll();
    }

    public void addSong(MusicItem item) {
        RecentSong song = new RecentSong(
                item.getVideoId(),
                item.getTitle(),
                item.getChannelTitle(),
                item.getThumbnailUrl(),
                System.currentTimeMillis()
        );

        Executors.newSingleThreadExecutor().execute(() -> dao.insert(song));
    }
}

