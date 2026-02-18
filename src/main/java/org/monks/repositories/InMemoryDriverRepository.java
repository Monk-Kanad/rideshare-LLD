package org.monks.repositories;

import org.monks.models.Driver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryDriverRepository implements DriverRepository {
    private final Map<String, Driver> drivers = new HashMap<>();

    @Override
    public Driver findById(String id) {
        return drivers.get(id);
    }

    @Override
    public void update(Driver driver) {

    }

    @Override
    public void saveDriver(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    @Override
    public List<Driver> findAllAvailable() {
        return drivers.values().stream()
                .filter(Driver::isAvailable)
                .toList();
    }
}
