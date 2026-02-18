package org.monks;

import org.monks.models.*;
import org.monks.repositories.InMemoryDriverRepository;
import org.monks.repositories.InMemoryRideRepository;
import org.monks.services.DriverService;
import org.monks.services.RiderService;
import org.monks.strategies.DistanceFareStrategy;
import org.monks.strategies.DriverMatchingStrategy;
import org.monks.strategies.FareStrategy;
import org.monks.strategies.NearestMatchingStrategy;

public class RideSharingApp {
    public static void main(String[] args) {
        // Repositories
        InMemoryDriverRepository driverRepo = new InMemoryDriverRepository();
        InMemoryRideRepository rideRepo = new InMemoryRideRepository();


        // Strategies
        DriverMatchingStrategy matchingStrategy = new NearestMatchingStrategy();
        FareStrategy fareStrategy = new DistanceFareStrategy();

        //Services
        DriverService driverService = new DriverService(driverRepo);
        RiderService riderService = new RiderService(rideRepo, driverRepo, matchingStrategy, fareStrategy);


        // Sample Locations (Mississauga/Toronto area)
        Location mississauga = new Location(43.5890, -79.6441); // Square One
        Location toronto = new Location(43.6532, -79.3832);    // Downtown
        Location etobicoke = new Location(43.6435, -79.5654);  // Near the airport

        Vehicle v1 = new Vehicle("v1", VehicleType.ECONOMY, "ABC-1234");
        Vehicle v2 = new Vehicle("v2", VehicleType.PREMIUM, "ABC-5678");

        // Register Drivers
        Driver d1 = new Driver("d1", "Alex Driver", "+1-416-555-0101", mississauga, v1);
        Driver d2 = new Driver("d2", "Alice Driver", "+1-416-555-0102", etobicoke, v2);

        driverService.registerDriver(d1);
        driverService.registerDriver(d2);

        // Rider
        Rider rajesh = new Rider("r1", "Rajesh Lohar", "+1-416-555-0303", toronto);

        System.out.println("\n=== START Rideshare Demo ===\n\n");
        System.out.println("Rider: " + rajesh.getName() + " requesting ride from " + toronto + " to " + mississauga);

        //Request Ride
        Ride ride1 = riderService.requestRide(rajesh, toronto, toronto);

        if (ride1.getDriver() != null) {
            //SIMULATION: start Ride
            riderService.startRide(ride1.getId());
            //SIMULATION: complete Ride
            riderService.completeRide(ride1.getId());
            //Rate the Driver
            var rating = new Rating("rt1", ride1, rajesh, ride1.getDriver(), RatingEnum.FIVE, "Great Ride !");
            System.out.println("Rating: Got " + rating.getStars() + " stars from " + rajesh.getName());
        }

        System.out.println("\n=== END Rideshare Demo ===");

    }
}