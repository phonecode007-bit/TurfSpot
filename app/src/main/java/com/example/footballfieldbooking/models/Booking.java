package com.example.footballfieldbooking.models;

public class Booking {
    private String id;
    private String userId;
    private String pitchId;
    private String pitchName;
    private String date;
    private String startTime;
    private int durationHours;
    private double totalAmount;
    private String status; // "Confirmed", "Cancelled"

    public Booking() {
    }

    public Booking(String id, String userId, String pitchId, String pitchName, String date, String startTime, int durationHours, double totalAmount, String status) {
        this.id = id;
        this.userId = userId;
        this.pitchId = pitchId;
        this.pitchName = pitchName;
        this.date = date;
        this.startTime = startTime;
        this.durationHours = durationHours;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getPitchId() { return pitchId; }
    public void setPitchId(String pitchId) { this.pitchId = pitchId; }

    public String getPitchName() { return pitchName; }
    public void setPitchName(String pitchName) { this.pitchName = pitchName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public int getDurationHours() { return durationHours; }
    public void setDurationHours(int durationHours) { this.durationHours = durationHours; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
