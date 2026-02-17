package com.example.youtubeplayer.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.entities.RecentSong;
import com.example.youtubeplayer.models.MusicItem;
import com.example.youtubeplayer.repositories.RecentSongsRepository;

import java.util.List;

public class RecentSongsViewModel extends AndroidViewModel {

    private final RecentSongsRepository repo;

    public RecentSongsViewModel(@NonNull Application application) {
        super(application);
        repo = new RecentSongsRepository(application);
    }

    public LiveData<List<RecentSong>> getRecentSongs() {
        return repo.getAllRecentSongs();
    }

    public void addToRecent(MusicItem item) {
        repo.addSong(item);
    }
}
