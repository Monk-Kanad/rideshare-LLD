package org.monks.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Ride {
    private final Integer id;
    private final Rider rider;
    private Driver driver;
    private final Location pickupLocation;
    private final Location dropoffLocation;
    private RideStatus status = RideStatus.REQUESTED;
    private double fare;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Ride(Integer id, Rider rider, Location pickupLocation, Location dropoffLocation) {
        this.id = id;
        this.rider = rider;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
    }

    public void accept(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.MATCHED;
        driver.setAvailable(false);
    }

    public void complete() {
        this.status = RideStatus.COMPLETED;
        this.endTime = LocalDateTime.now();
        if(driver != null){
            driver.setAvailable(true);
            // Auto-rate example
            driver.setRating(driver.getRating() + 0.1); // Simple feedback
        }
    }

    public void start() {
        this.status = RideStatus.STARTED;
        this.startTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Ride[" + id + "]: " + rider.getName() + " -> " + dropoffLocation +
                " | Status: " + status + " | Fare: $" + String.format("%.2f", fare);
    }

    public void cancel() {
        this.status = RideStatus.CANCELLED;
        if(driver != null){
            driver.setAvailable(true);
        }
    }
}
