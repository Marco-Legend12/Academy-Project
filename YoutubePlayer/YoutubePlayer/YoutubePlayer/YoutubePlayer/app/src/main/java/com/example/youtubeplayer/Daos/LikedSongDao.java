package com.example.youtubeplayer.Daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.youtubeplayer.entities.LikedSong;

import java.util.List;

@Dao
public interface LikedSongDao {

    @Query("SELECT * FROM liked_songs")
    LiveData<List<LikedSong>> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LikedSong song);

    @Delete
    void delete(LikedSong song);

    @Query("SELECT EXISTS(SELECT 1 FROM liked_songs WHERE videoId = :id)")
    boolean isLiked(String id);
}
