/** Entry point: Vehicle Rental Management System demo. */
public class VehicleRentalDemo {
    public static void main(String[] args) {
        System.out.println("===== 1. Constructor chaining =====");
        Vehicle car = new Car("KA01AB1234", "Toyota Innova", 3000.0, "Diesel", 7);
        System.out.println();
        Vehicle bike = new Bike("KA02CD5678", "Royal Enfield", 800.0, "Petrol", 350);
        System.out.println();
        Vehicle truck = new Truck("KA03EF9012", "Tata 407", 2500.0, "Diesel", 2.5);
        System.out.println();
        Vehicle bicycle = new Bicycle("KA04GH3456", "Hero Sprint", 150.0, 21);

        RentalService service = new RentalService();
        service.addVehicle(car);
        service.addVehicle(bike);
        service.addVehicle(truck);
        service.addVehicle(bicycle);

        System.out.println("\n===== 2. final method + toString() =====");
        car.displayRegistration();
        service.showFleet();

        System.out.println("\n===== 3. Dynamic method dispatch (calculateRent) =====");
        Vehicle[] vehicles = {car, bike, truck, bicycle};
        for (Vehicle v : vehicles) {
            System.out.println(v.brand + " for 7 days = Rs." + v.calculateRent(7));
        }
        System.out.println("Total for the whole fleet for 2 days = Rs." + service.totalRentFor(2));

        System.out.println("\n===== 4. One method, two interfaces =====");
        Car rawCar = new Car("KA05IJ7890", "Maruti Swift", 1500.0, "Petrol", 5);
        Rentable asRentable = rawCar;
        Insurable asInsurable = rawCar;
        service.addVehicle(rawCar);
        // Both references call the exact same Car.rent(...) method
        asRentable.rent("Ankit", 2);
        System.out.println("---");
        asInsurable.rent("Priya", 3); // Already rented, so rejected
        System.out.println("Insurance for 3 days = Rs." + asInsurable.calculateInsurance(3));

        System.out.println("\n===== 5. Default methods (used and overridden) =====");
        service.rentVehicle("KA01AB1234", "Rahul", 7);   // Car: inherits default printConfirmation
        System.out.println("---");
        service.rentVehicle("KA02CD5678", "Sneha", 3);   // Bike: overridden printConfirmation
        System.out.println("---");
        service.rentVehicle("KA03EF9012", "Kiran", 2);   // Truck: overridden calculateInsurance
        System.out.println("---");
        service.rentVehicle("KA04GH3456", "Meena", 1);   // Bicycle

        System.out.println("\n===== 6. Availability, returns and errors =====");
        service.showAvailableVehicles();
        service.rentVehicle("KA02CD5678", "Arjun", 1);   // Already rented
        service.returnVehicle("KA02CD5678");
        service.rentVehicle("KA02CD5678", "Arjun", 1);   // Rented successfully now
        service.rentVehicle("KA99ZZ0000", "Nobody", 1);  // Not found
        service.returnVehicle("KA99ZZ0000");
        try {
            bike.calculateRent(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        ((MotorVehicle) bike).refuel();
    }
}
