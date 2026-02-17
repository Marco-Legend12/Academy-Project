package com.example.youtubeplayer.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.entities.Playlist;
import com.example.youtubeplayer.entities.PlaylistSong;
import com.example.youtubeplayer.repositories.PlaylistRepository;

import java.util.List;
import java.util.function.Consumer;

public class PlaylistViewModel extends AndroidViewModel {

    private final PlaylistRepository repo;

    public PlaylistViewModel(@NonNull Application application) {
        super(application);
        repo = new PlaylistRepository(application);
    }

    // -- Playlists --

    public LiveData<List<Playlist>> getAllPlaylists() {
        return repo.getAllPlaylists();
    }

    public void createPlaylist(String name, Consumer<Long> callback) {
        repo.createPlaylist(name, callback);
    }

    public void deletePlaylist(Playlist playlist) {
        repo.deletePlaylist(playlist);
    }

    // -- Playlist Songs --

    public LiveData<List<PlaylistSong>> getSongsInPlaylist(int playlistId) {
        return repo.getSongsInPlaylist(playlistId);
    }

    public void addSongToPlaylist(PlaylistSong song) {
        repo.addSongToPlaylist(song);
    }

    public void removeSongFromPlaylist(int playlistId, String videoId) {
        repo.removeSongFromPlaylist(playlistId, videoId);
    }

    public void isSongInPlaylist(int playlistId, String videoId, Consumer<Boolean> callback) {
        repo.isSongInPlaylist(playlistId, videoId, callback);
    }
}
