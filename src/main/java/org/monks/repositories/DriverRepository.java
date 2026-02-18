package org.monks.repositories;

import org.monks.models.Driver;

import java.util.List;

public interface DriverRepository {

    Driver findById(String id);
    void update(Driver driver); // For in-memory, reference-based
    void saveDriver(Driver driver);
    List<Driver> findAllAvailable();
}
