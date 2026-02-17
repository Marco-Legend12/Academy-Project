package com.example.youtubeplayer.Daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.youtubeplayer.entities.Playlist;
import com.example.youtubeplayer.entities.PlaylistSong;

import java.util.List;

@Dao
public interface PlaylistDao {

    // -- Playlists --

    @Insert
    long createPlaylist(Playlist playlist); // returns new playlist ID

    @Query("SELECT * FROM playlists")
    LiveData<List<Playlist>> getAllPlaylists();

    @Delete
    void deletePlaylist(Playlist playlist);

    // -- Songs --

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addSongToPlaylist(PlaylistSong song);

    @Query("SELECT * FROM playlist_songs WHERE playlistId = :playlistId")
    LiveData<List<PlaylistSong>> getSongsInPlaylist(int playlistId);

    @Query("SELECT EXISTS(SELECT 1 FROM playlist_songs WHERE playlistId = :playlistId AND videoId = :videoId)")
    boolean isSongInPlaylist(int playlistId, String videoId);

    @Query("DELETE FROM playlist_songs WHERE playlistId = :playlistId AND videoId = :videoId")
    void removeSongFromPlaylist(int playlistId, String videoId);
}
