package com.example.youtubeplayer.repositories;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;

import com.example.youtubeplayer.Daos.PlaylistDao;
import com.example.youtubeplayer.database.AppDatabase;
import com.example.youtubeplayer.entities.Playlist;
import com.example.youtubeplayer.entities.PlaylistSong;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class PlaylistRepository {

    private final PlaylistDao dao;

    public PlaylistRepository(Context context) {
        dao = AppDatabase.getInstance(context).playlistDao();
    }

    // -- Playlists --

    public LiveData<List<Playlist>> getAllPlaylists() {
        return dao.getAllPlaylists();
    }

    public void createPlaylist(String name, Consumer<Long> callback) {
        Executors.newSingleThreadExecutor().execute(() -> {
            long id = dao.createPlaylist(new Playlist(name));
            new Handler(Looper.getMainLooper()).post(() -> callback.accept(id));
        });
    }

    public void deletePlaylist(Playlist playlist) {
        Executors.newSingleThreadExecutor().execute(() -> dao.deletePlaylist(playlist));
    }

    // -- Playlist Songs --

    public LiveData<List<PlaylistSong>> getSongsInPlaylist(int playlistId) {
        return dao.getSongsInPlaylist(playlistId);
    }

    public void addSongToPlaylist(PlaylistSong song) {
        Executors.newSingleThreadExecutor().execute(() -> dao.addSongToPlaylist(song));
    }

    public void removeSongFromPlaylist(int playlistId, String videoId) {
        Executors.newSingleThreadExecutor().execute(() -> dao.removeSongFromPlaylist(playlistId, videoId));
    }

    public void isSongInPlaylist(int playlistId, String videoId, Consumer<Boolean> callback) {
        Executors.newSingleThreadExecutor().execute(() -> {
            boolean exists = dao.isSongInPlaylist(playlistId, videoId);
            new Handler(Looper.getMainLooper()).post(() -> callback.accept(exists));
        });
    }
}
