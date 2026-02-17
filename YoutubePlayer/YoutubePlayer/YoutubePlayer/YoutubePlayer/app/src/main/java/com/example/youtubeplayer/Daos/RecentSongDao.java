package com.example.youtubeplayer.Daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.youtubeplayer.entities.RecentSong;

import java.util.List;

@Dao
public interface RecentSongDao {

    @Query("SELECT * FROM recent_songs ORDER BY timestamp DESC")
    LiveData<List<RecentSong>> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(RecentSong song);
}

