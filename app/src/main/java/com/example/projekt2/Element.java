package com.example.projekt2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

//reprezentacja tabeli w baziee / klasa mapuje
@Entity(tableName = "element_table")
public class Element {
    //kolumny w tabeli
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String manufacturer;
    private String model;
    private String androidVersion;
    private String www;

    public Element(String manufacturer, String model, String androidVersion, String www) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.androidVersion = androidVersion;
        this.www = www;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public String getAndroidVersion() {
        return androidVersion;
    }

    public String getWww() {
        return www;
    }

}
