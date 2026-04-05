package com.vit.shuttletracker.model;

import jakarta.persistence.*;

@Entity
public class Shuttle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shuttleNumber;
    private String route;
    private double latitude;
    private double longitude;
    private int capacity;
    private int occupancy;
    private String status;

    public Shuttle() {}

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getShuttleNumber() { return shuttleNumber; }
    public void setShuttleNumber(String shuttleNumber) { this.shuttleNumber = shuttleNumber; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getOccupancy() { return occupancy; }
    public void setOccupancy(int occupancy) { this.occupancy = occupancy; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}