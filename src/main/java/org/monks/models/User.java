package org.monks.models;

public abstract class User {

    private final String id;
    private final String name;
    private final String phone;
    protected Location currentLocation;

    public User(String id, String name, String phone, Location currentLocation) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.currentLocation = currentLocation;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location location) {
        this.currentLocation = location;
    }

    @Override
    public String toString() {
        return name + " (" + id + ") at " + currentLocation;
    }

}
