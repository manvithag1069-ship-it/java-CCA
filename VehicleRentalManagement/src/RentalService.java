import java.util.ArrayList;
import java.util.List;

/** Manages the fleet. Works only with the Vehicle / Rentable types (polymorphism). */
class RentalService {
    private final List<Vehicle> fleet = new ArrayList<>();

    void addVehicle(Vehicle vehicle) {
        fleet.add(vehicle);
    }

    Vehicle findByRegistration(String registrationNo) {
        for (Vehicle v : fleet) {
            if (v.registrationNo.equalsIgnoreCase(registrationNo)) {
                return v;
            }
        }
        return null;
    }

    void showFleet() {
        for (Vehicle v : fleet) {
            System.out.println(v); // Calls the overridden toString()
        }
    }

    void showAvailableVehicles() {
        int count = 0;
        for (Vehicle v : fleet) {
            if (v.isAvailable()) {
                System.out.println(v);
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No vehicles are currently available.");
        }
    }

    void rentVehicle(String registrationNo, String customerName, int days) {
        Vehicle v = findByRegistration(registrationNo);
        if (v == null) {
            System.out.println("Vehicle " + registrationNo + " not found.");
            return;
        }
        if (v instanceof Rentable) {
            ((Rentable) v).rent(customerName, days);
        } else {
            System.out.println(registrationNo + " cannot be rented.");
        }
    }

    void returnVehicle(String registrationNo) {
        Vehicle v = findByRegistration(registrationNo);
        if (v == null) {
            System.out.println("Vehicle " + registrationNo + " not found.");
        } else if (v.isAvailable()) {
            System.out.println(registrationNo + " was not rented out.");
        } else {
            v.markReturned();
            System.out.println(v.brand + " (" + registrationNo + ") returned and is available again.");
        }
    }

    double totalRentFor(int days) {
        double total = 0;
        for (Vehicle v : fleet) {
            total += v.calculateRent(days); // Dynamic dispatch: each subclass's own formula
        }
        return total;
    }
}
