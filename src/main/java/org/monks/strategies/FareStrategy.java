package org.monks.strategies;

import org.monks.models.Ride;

public interface FareStrategy {
    Integer calculateFare(Ride ride);
}
