package org.monks.strategies;

import org.monks.models.Driver;
import org.monks.models.Ride;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestMatchingStrategy implements DriverMatchingStrategy{
    @Override
    public Optional<Driver> match(Ride ride, List<Driver> availableDrivers) {
        return availableDrivers.stream()
                .min(Comparator.comparingDouble(d ->
                        d.getCurrentLocation().distanceTo(ride.getPickupLocation())));
    }
}
