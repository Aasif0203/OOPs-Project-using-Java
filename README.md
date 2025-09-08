# Airport Management System

A Java-based airport simulation project that demonstrates Object-Oriented Programming (OOP) concepts and concurrent programming using multithreading.

## Project Overview

This project simulates an airport management system where airplanes can take off, land, and use airport facilities like runways and gates. The simulation uses multithreading to handle multiple airplanes concurrently, demonstrating real-world airport operations.

## Features

- **Concurrent Airplane Operations**: Multiple airplanes can operate simultaneously using Java threads
- **State Management**: Airplanes have different states (AT_GATE, IN_AIR, etc.)
- **Resource Management**: Runways and gates are shared resources managed by the control tower
- **Advanced Queue Management**: 
  - Automatic queuing for planes denied runway/gate access
  - Landing priority over takeoff requests for safety
  - Gate assignment queue for arriving flights
- **Real-time Simulation**: Dynamic simulation of airport activities with proper synchronization

## Classes Description

### Airport
- **Purpose**: Main entry point of the application
- **Functionality**: Initializes the control tower, creates runways, and spawns airplane threads

### Airplane
- **Purpose**: Represents an airplane in the system
- **Key Features**:
  - Implements `Runnable` interface for multithreading
  - Has flight number, airline, and current state
  - Follows a lifecycle based on current state
  - Interacts with control tower for permissions

### ControlTower
- **Purpose**: Central management system for airport operations
- **Key Features**:
  - Manages runways and gates with intelligent allocation
  - Handles landing and takeoff queues with priority system
  - Landing planes have priority over takeoff requests
  - Automatic gate assignment for arriving flights
  - Provides synchronized methods for thread safety
  - Coordinates between different airplanes

### AirplaneState
- **Purpose**: Enum defining possible airplane states
- **States**: AT_GATE, IN_AIR, and other operational states

### Runway & Gate
- **Purpose**: Represent airport resources
- **Functionality**: Managed by the control tower for airplane operations

## Sample Console Output

When you run the simulation, you'll see output similar to this:

```
--- Airport Simulation with Concurrency Started ---

R1 has been created and is free.
R2 has been created and is free.
Flight UA123 (United) created with state: AT_GATE
Flight DL456 (Delta) created with state: AT_GATE
Flight LH789 (Lufthansa) created with state: IN_AIR
Flight BA910 (British Airways) created with state: IN_AIR
ControlTower: Approving takeoff for UA123
Runway R1 is now occupied by Flight UA123.
ControlTower: Approving landing for BA910
Runway R2 is now occupied by Flight BA910.
Flight UA123 is cleared for takeoff, now taxiing.
Flight BA910 is cleared for landing.
Flight UA123 is taxiing to runway (8 seconds).
Flight BA910 is landing (6 seconds).
Flight BA910 has landed.
Flight BA910 is clear of Runway R2.
Flight BA910 is taxiing to gate (7 seconds).
Flight UA123 taking off (5 seconds).
ControlTower: Approving takeoff for DL456
Runway R2 is now occupied by Flight DL456.
Flight DL456 is cleared for takeoff, now taxiing.
Flight DL456 is taxiing to runway (8 seconds).
Flight UA123 is IN THE AIR.
Flight BA910 has arrived at the gate.
Flight UA123 is clear of Runway R1.
ControlTower: Approving landing for LH789
Runway R1 is now occupied by Flight LH789.
Flight LH789 is cleared for landing.
Flight LH789 is landing (6 seconds).
Flight DL456 taking off (5 seconds).
Flight LH789 has landed.
Flight LH789 is clear of Runway R1.
Flight LH789 is taxiing to gate (7 seconds).
Flight DL456 is IN THE AIR.
Flight DL456 is clear of Runway R2.
Flight LH789 has arrived at the gate.
```

### What the Output Shows:
- **Initialization**: Runways, gates, and airplanes are created
- **Intelligent Queuing**: Planes are automatically queued when resources are unavailable
- **Landing Priority**: Landing planes get priority access to runways over takeoff requests
- **Gate Management**: Automatic gate assignment for both departing and arriving flights
- **Concurrent Operations**: Multiple airplanes operate simultaneously with proper coordination
- **Resource Management**: Runways and gates are allocated and freed dynamically
- **State Transitions**: Airplanes move through different states with realistic timing
- **Queue Processing**: Control tower automatically processes queues when resources become available

## Key OOP Concepts Demonstrated

1. **Encapsulation**: Private fields with public methods for controlled access
2. **Inheritance**: Implementing interfaces (Runnable)
3. **Polymorphism**: Different airplane types with common interface
4. **Abstraction**: Abstract representation of real-world airport entities

## Concurrency Features

- **Multithreading**: Each airplane runs in its own thread
- **Synchronization**: Thread-safe operations in ControlTower
- **Resource Sharing**: Multiple threads accessing shared runways and gates
- **Advanced Queue Management**: 
  - Separate queues for landing, takeoff, and gate assignment
  - Priority-based resource allocation (landing > takeoff)
  - Automatic queue processing when resources become available

## Sample Airlines in Simulation

- United Airlines (UA123)
- Delta Airlines (DL456)
- Lufthansa (LH789)
- British Airways (BA910)


