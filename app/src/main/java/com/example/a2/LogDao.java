package com.example.a2;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LogDao {

    @Insert
    void insert(LogEntity log);

    @Query("SELECT * FROM logs ORDER BY id DESC")
    List<LogEntity> getAll();

    @Query("SELECT * FROM logs WHERE type = :filter ORDER BY id DESC")
    List<LogEntity> getFiltered(String filter);
}
