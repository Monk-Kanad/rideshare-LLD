package org.monks.services;

import lombok.RequiredArgsConstructor;
import org.monks.models.*;
import org.monks.repositories.DriverRepository;
import org.monks.repositories.RideRepository;
import org.monks.strategies.DriverMatchingStrategy;
import org.monks.strategies.FareStrategy;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@RequiredArgsConstructor
public class RiderService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final DriverMatchingStrategy driverMatchingStrategy;
    private final FareStrategy fareStrategy;

    public Ride requestRide(Rider rider, Location pickup, Location dropoff) {
        var random = new Random();
        int id = random.nextInt(10_000);
        var ride = new Ride(id, rider, pickup, dropoff);
        rideRepository.saveRide(ride);

        //Find Available Drivers
        List<Driver> availableDrivers = driverRepository.findAllAvailable();
        Optional<Driver> driverOpt = driverMatchingStrategy.match(ride, availableDrivers);
        if (driverOpt.isPresent()) {
            Driver driver = driverOpt.get();
            ride.accept(driver);
            ride.setFare(fareStrategy.calculateFare(ride));
            rider.addRide(ride);
            System.out.println("Ride matched! Driver: " + driver.getName() +
                    " | ETA: ~" + (int) (ride.getPickupLocation().distanceTo(driver.getCurrentLocation()) * 2) + " mins");
        } else {
            System.out.println("No drivers available nearby.");
        }
        return ride;
    }

    public void startRide(Integer rideId) {
        Ride ride = rideRepository.findById(rideId);
        if (ride != null && ride.getStatus() == RideStatus.MATCHED) {
            ride.start();
            System.out.println("Ride started: " + ride);
        }
    }

    public void completeRide(Integer rideId) {
        Ride ride = rideRepository.findById(rideId);
        if (ride != null && ride.getStatus() == RideStatus.STARTED) {
            ride.complete();
            // Process payment
            var random = new Random();
            var paymentId = random.nextInt(1000,9999);
            var payment= new Payment(paymentId, ride, ride.getFare(), PaymentMethod.CARD);
            payment.process();
            System.out.println("Ride completed: " + ride);
        }
    }

    public void cancelRide(Integer rideId) {
        Ride ride = rideRepository.findById(rideId);
        if (ride != null) {
            ride.cancel();
            System.out.println("Ride cancelled: " + ride);
        }
    }
}
