package com.um.projectmad;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "emergency_contacts")
public class EmergencyContact {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String phone;
    public String category;

    public EmergencyContact(String name, String phone, String category) {
        this.name = name;
        this.phone = phone;
        this.category = category;
    }
}
