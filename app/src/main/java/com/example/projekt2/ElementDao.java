package com.example.projekt2;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
//operacje na bazie danych
// Data Access Object
@Dao
public interface ElementDao {


    @Query("DELETE FROM element_table")
    void deleteAll();

    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insert(Element element);

    @Delete
    void delete(Element element);

    @Update
    int update(Element element);
    //jak bedzie DESC to bedzie na odwrot
    @Query("SELECT * FROM element_table ORDER BY id ASC")
    LiveData<List<Element>> getAlphabetizedElements();
    //wynik zwracany jako obiekt LiveData
    //LiveData umozliwia obserwowanie danych i reagowanie na zmiany w czasie rzeczywisstym
}