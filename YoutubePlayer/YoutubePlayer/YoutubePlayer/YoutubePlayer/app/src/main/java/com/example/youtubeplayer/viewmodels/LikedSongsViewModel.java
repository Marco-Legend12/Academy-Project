package com.example.youtubeplayer.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.entities.LikedSong;
import com.example.youtubeplayer.repositories.LikedSongsRepository;

import java.util.List;
import java.util.function.Consumer;

public class LikedSongsViewModel extends AndroidViewModel {

    private final LikedSongsRepository repository;

    public LikedSongsViewModel(@NonNull Application application) {
        super(application);
        repository = new LikedSongsRepository(application);
    }

    public LiveData<List<LikedSong>> getLikedSongs() {
        return repository.getAllLikedSongs();
    }

    public void likeSong(LikedSong song) {
        repository.likeSong(song);
    }

    public void unlikeSong(LikedSong song) {
        repository.unlikeSong(song);
    }

    public void isLiked(String videoId, Consumer<Boolean> callback) {
        repository.isLiked(videoId, callback);
    }
}
