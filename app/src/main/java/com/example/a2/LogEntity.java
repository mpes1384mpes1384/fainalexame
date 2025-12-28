package com.example.a2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "logs")
public class LogEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String type;
    public String time;

    public LogEntity(String type, String time) {
        this.type = type;
        this.time = time;
    }
}
