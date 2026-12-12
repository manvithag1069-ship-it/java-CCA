# Vehicle Rental Management System (Java CCA)

A console-based Java project demonstrating core OOP concepts through a vehicle rental domain.

## OOP concepts covered
| Concept | Where |
|---|---|
| Abstract classes and abstract methods | `Vehicle`, `MotorVehicle` (`calculateRent`) |
| Constructor chaining with `super(...)` | `Vehicle` -> `MotorVehicle` -> `Car` / `Bike` / `Truck` |
| `final` methods | `Vehicle.displayRegistration`, `isAvailable`, `markRented`, `markReturned`, `validateDays` |
| Overriding `Object.toString()` | `Vehicle.toString` |
| Dynamic method dispatch | `Vehicle` references calling `calculateRent` in `VehicleRentalDemo` and `RentalService` |
| Interfaces with default methods | `Rentable.printConfirmation`, `Insurable.calculateInsurance`, `Insurable.logAudit` |
| One method satisfying two interfaces | `Car.rent` and `Truck.rent` implement both `Rentable.rent` and `Insurable.rent` |
| Overriding default methods | `Bike.printConfirmation`, `Truck.calculateInsurance` |
| Exception handling | `IllegalArgumentException` for invalid rate or days |

## Class overview
```
Vehicle (abstract)
 |-- MotorVehicle (abstract)
 |    |-- Car      implements Rentable, Insurable
 |    |-- Bike     implements Rentable
 |    `-- Truck    implements Rentable, Insurable
 `-- Bicycle       implements Rentable
RentalService  - manages the fleet
VehicleRentalDemo - main class
```

## Run
Requires JDK 8 or later.
```
cd src
javac *.java
java VehicleRentalDemo
```

## Team members
Add each member's name and roll number here, and make sure every member has committed to this repository.
