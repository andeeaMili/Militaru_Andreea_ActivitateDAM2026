package com.example.dams10;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.dams10.Amanet2;
import com.example.dams10.AmanetDAO;

@Database(entities = {Amanet2.class}, version = 1)
public abstract class AmanetDatabase extends RoomDatabase {
    public abstract AmanetDAO amanetDAO();
}