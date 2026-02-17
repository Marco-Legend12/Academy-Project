package com.example.youtubeplayer.repositories;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.Daos.LikedSongDao;
import com.example.youtubeplayer.database.AppDatabase;
import com.example.youtubeplayer.entities.LikedSong;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class LikedSongsRepository {

    private final LikedSongDao dao;

    public LikedSongsRepository(Context context) {
        dao = AppDatabase.getInstance(context).likedSongDao();
    }

    public LiveData<List<LikedSong>> getAllLikedSongs() {
        return dao.getAll();
    }

    public void likeSong(LikedSong song) {
        Executors.newSingleThreadExecutor().execute(() -> dao.insert(song));
    }

    public void unlikeSong(LikedSong song) {
        Executors.newSingleThreadExecutor().execute(() -> dao.delete(song));
    }

    public void isLiked(String id, Consumer<Boolean> callback) {
        Executors.newSingleThreadExecutor().execute(() -> {
            boolean liked = dao.isLiked(id);
            new Handler(Looper.getMainLooper()).post(() -> callback.accept(liked));
        });
    }
}
