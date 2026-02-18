# Rideshare App – Low-Level Design & Implementation (Java)

A clean, object-oriented, low-level design implementation of a simplified **rideshare application** (inspired by Uber/Lyft) written in pure Java (no frameworks).

Designed to demonstrate good software design principles suitable for system design interviews, university projects, or as a foundation for a more complete production system.

## Features Implemented

- User hierarchy (Rider ↔ Driver) with inheritance
- Realistic geolocation with Haversine distance formula
- Ride lifecycle: REQUESTED → MATCHED → STARTED → COMPLETED / CANCELLED
- Nearest driver matching strategy (extensible: OPEN/CLOSED principle)
- Distance-based fare calculation (extensible via strategy pattern)
- In-memory repositories (easy to swap with real DB)
- Full ride & payment simulation in console
- Driver availability & location updates
- Basic payment(TODO: Implement Factory Design Pattern to support multiple payment method) & rating models

## Design Highlights

- SOLID principles applied
- Strategy pattern for driver matching & pricing
- Repository pattern for data access
- Clean domain model with proper encapsulation


## UML Diagrams
![Class Diagram](./images/rideshare-UML-diagram.svg)

## Sequence Diagrams
![Class Diagram](./images/rideshare-sequence-diagram.svg)

