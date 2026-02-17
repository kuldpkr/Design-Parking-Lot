# Simple Parking Lot Design

This project is a classic object-oriented design exercise that models a simple parking lot system in Java. It demonstrates core OOP principles like inheritance, encapsulation, and polymorphism to solve a common real-world problem.

## Project Overview

The system is designed to manage a parking lot with a fixed number of spots of different sizes. It can handle various types of vehicles, each with specific rules about where they can park. The primary goal is to efficiently find a suitable spot for an incoming vehicle and to free up spots when a vehicle leaves.

## Features

*   **Multiple Spot Sizes:** The parking lot supports `SMALL`, `MEDIUM`, and `LARGE` spots.
*   **Multiple Vehicle Types:** The system can handle `Motorcycle`, `Car`, and `Bus`.
*   **Parking Logic:**
    *   A **Motorcycle** can park in a `SMALL`, `MEDIUM`, or `LARGE` spot.
    *   A **Car** can park in a `MEDIUM` or `LARGE` spot.
    *   A **Bus** can only park in a `LARGE` spot.
*   **Efficient Parking Strategy:** The system prioritizes using the smallest possible spot for a vehicle to save larger spots for bigger vehicles (e.g., a Motorcycle will take a `SMALL` spot before a `MEDIUM` one).
*   **Core Operations:**
    *   `parkVehicle(Vehicle vehicle)`: Finds an available spot and parks the vehicle.
    *   `unParkVehicle(Vehicle vehicle)`: Vacates the spot occupied by the vehicle.

## Design

The project is structured around a few key classes:

*   `ParkingLot`: The main class that manages all the parking spots and orchestrates the parking/un-parking logic. It uses a `Map<SpotSize, List<ParkingSpot>>` for efficient lookup of available spots by size.
*   `ParkingSpot`: Represents a single parking spot with properties like `spotNumber`, `spotSize`, and its availability status (`isOccupied`).
*   `Vehicle`: A base class for all vehicles. It defines the common interface and properties.
    *   `MotorCycle`, `Car`, `Bus`: Concrete subclasses of `Vehicle` that define their specific parking requirements.
*   `SpotSize`: An `enum` used to represent the different sizes of parking spots, ensuring type safety.

## How to Run

1.  Ensure you have a Java Development Kit (JDK) installed.
2.  Compile all the `.java` files within the `src` directory.
3.  Run the `Main` class located at `src/com/parkinglot/design/Main.java`.

The `main` method in the `Main` class provides a simple demonstration of the system's functionality. It initializes a parking lot, attempts to park several vehicles (including a case where a spot is not available), un-parks a vehicle, and then successfully parks another vehicle in the newly freed spot.

## Future Enhancements

This simple design can be extended with more complex features, such as:

*   **Ticketing System:** Generate a ticket upon parking, which is required for un-parking.
*   **Billing/Fees:** Calculate parking fees based on the duration of the stay and vehicle type.
*   **Multiple Levels:** Extend the design to support a multi-story parking garage.
*   **Concurrency:** Handle multiple vehicles trying to park or un-park at the same time in a thread-safe manner.
*   **Database Integration:** Persist the state of the parking lot to a database.