package org.monks.models;

public class Driver extends User {
    private final Vehicle vehicle;
    private double rating = 5.0;
    private boolean available = true;


    public Driver(String id, String name, String phone, Location currentLocation, Vehicle vehicle) {
        super(id, name, phone, currentLocation);
        this.vehicle = vehicle;
    }

    public Vehicle getVehicle() { return vehicle; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = Math.max(1.0, Math.min(5.0, rating)); }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void updateLocation(Location location) {
        setCurrentLocation(location);
    }
}
