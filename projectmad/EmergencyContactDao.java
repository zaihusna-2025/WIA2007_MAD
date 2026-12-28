package com.um.projectmad;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EmergencyContactDao {

    @Query("SELECT * FROM emergency_contacts ORDER BY id DESC")
    List<EmergencyContact> getAll();

    @Insert
    long insert(EmergencyContact contact);

    @Delete
    void delete(EmergencyContact contact);
}