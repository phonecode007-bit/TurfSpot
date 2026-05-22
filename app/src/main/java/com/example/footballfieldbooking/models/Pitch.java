package com.example.footballfieldbooking.models;

import java.io.Serializable;

public class Pitch implements Serializable {
    private String id;
    private String name;
    private String location;
    private double hourlyRate;
    private String description;

    public Pitch() {
        // Required for Firebase
    }

    public Pitch(String id, String name, String location, double hourlyRate, String description) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.hourlyRate = hourlyRate;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
