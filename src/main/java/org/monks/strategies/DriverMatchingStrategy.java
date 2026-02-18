package org.monks.strategies;

import org.monks.models.Driver;
import org.monks.models.Ride;

import java.util.List;
import java.util.Optional;

public interface DriverMatchingStrategy {
    Optional<Driver> match(Ride ride, List<Driver> availableDrivers);
}
