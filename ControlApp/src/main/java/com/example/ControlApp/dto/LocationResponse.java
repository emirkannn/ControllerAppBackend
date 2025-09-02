package com.example.ControlApp.dto;

public class LocationResponse {
    private String childId;
    private double latitude;
    private double longitude;

    public LocationResponse() {}

    public LocationResponse(String childId, double latitude, double longitude) {
        this.childId = childId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getChildId() {
        return childId;
    }

    public void setChildId(String childId) {
        this.childId = childId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
