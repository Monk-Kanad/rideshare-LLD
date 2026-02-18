package org.monks.repositories;

import org.monks.models.Ride;
import org.monks.models.Rider;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryRideRepository implements RideRepository {
    private final Map<Integer, Ride> rides = new HashMap<>();

    @Override
    public void saveRide(Ride ride) {
        rides.put(ride.getId(), ride);
    }

    @Override
    public Ride findById(Integer rideId) {
        return rides.get(rideId);
    }

    @Override
    public List<Ride> findByRider(Rider rider) {
        return rides.values().stream()
                .filter(ride -> ride.getRider().getId().equals(rider.getId()))
                .toList();
    }
}
