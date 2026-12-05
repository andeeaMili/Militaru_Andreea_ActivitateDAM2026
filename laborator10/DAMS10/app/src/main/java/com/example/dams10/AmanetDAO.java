package com.example.dams10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface AmanetDAO {
    @Insert
    void insertAmanet(Amanet2 amanet);

    @Query("SELECT * FROM Amanet")
    List<Amanet2> getAllAmanet();

    @Delete
    void delete(Amanet2 amanet);

    @Update
    void update(Amanet2 amanet);

    @Query("SELECT * FROM Amanet WHERE id = :id")
    Amanet2 getById(int id);

    @Query("SELECT COUNT(*) FROM Amanet")
    int count();
}
