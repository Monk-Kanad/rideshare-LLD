package org.monks.services;

import lombok.AllArgsConstructor;
import org.monks.models.Driver;
import org.monks.models.Location;
import org.monks.repositories.DriverRepository;

// DriverService.java (For driver ops)
@AllArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;

    public void registerDriver(Driver driver){
        driverRepository.saveDriver(driver);
        System.out.println("Driver registered: " + driver.getName());
    }

    public void updateLocation(String driverId, Location location) {
        Driver driver = driverRepository.findById(driverId);
        if (driver != null) {
            driver.updateLocation(location);
        }
    }

    public void goOnline(String driverId) {
        Driver driver = driverRepository.findById(driverId);
        if (driver != null) {
            driver.setAvailable(true);
        }
    }

    public void goOffline(String driverId) {
        Driver driver = driverRepository.findById(driverId);
        if (driver != null) {
            driver.setAvailable(false);
        }
    }
}
