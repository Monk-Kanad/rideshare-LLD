package org.monks.strategies;

import org.monks.models.Ride;

public class DistanceFareStrategy implements FareStrategy{
    private static final double BASE_FARE = 2.0;
    private static final double PER_KM = 1.5;

    @Override
    public Integer calculateFare(Ride ride) {
        double distanceKm = ride.getPickupLocation().distanceTo(ride.getDropoffLocation());
        return (int) Math.floor(BASE_FARE + (distanceKm * PER_KM));
    }
}
