/** Concrete class: Car -> MotorVehicle -> Vehicle; implements two interfaces. */
class Car extends MotorVehicle implements Rentable, Insurable {
    private int seats;

    Car(String registrationNo, String brand, double baseRatePerDay, String fuelType, int seats) {
        super(registrationNo, brand, baseRatePerDay, fuelType); // Calls MotorVehicle constructor
        this.seats = seats;
        System.out.println("3. Car constructor called.");
    }

    // Implements Vehicle.calculateRent: 10% discount for rentals of 7 days or more
    @Override
    public double calculateRent(int days) {
        validateDays(days);
        double rent = baseRatePerDay * days;
        if (days >= 7) {
            rent = rent * 0.90;
        }
        return rent;
    }

    // One single method satisfies BOTH Rentable.rent and Insurable.rent
    @Override
    public void rent(String customerName, int days) {
        if (!isAvailable()) {
            System.out.println(brand + " (" + registrationNo + ") is not available for rent.");
            return;
        }
        double rent = calculateRent(days);
        double insurance = calculateInsurance(days);
        markRented();
        System.out.println(customerName + " rented " + seats + "-seater car " + brand
                + " for " + days + " day(s). Rent: Rs." + rent + ", Insurance: Rs." + insurance);
        logAudit("Car rental " + registrationNo + " by " + customerName);
        printConfirmation(customerName, rent + insurance);
    }
}
