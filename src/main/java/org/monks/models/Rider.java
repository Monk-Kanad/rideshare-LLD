package org.monks.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rider extends User{
    private final List<Ride> rideHistory = new ArrayList<>();
    public Rider(String id, String name, String phone, Location currentLocation) {
        super(id, name, phone, currentLocation);
    }

    public void addRide(Ride ride){
        rideHistory.add(ride);
    }

    public List<Ride> getRideHistory(){
        return Collections.unmodifiableList(rideHistory);
    }
}
