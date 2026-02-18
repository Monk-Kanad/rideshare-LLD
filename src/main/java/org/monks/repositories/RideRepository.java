package org.monks.repositories;

import org.monks.models.Ride;
import org.monks.models.Rider;

import java.util.List;

public interface RideRepository {
    void saveRide(Ride ride);

    Ride findById(Integer rideId);
    List<Ride> findByRider(Rider rider);
}
