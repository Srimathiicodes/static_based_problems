
class RentalVehicle {

    // Instance variables
    String registrationNumber;
    String vehicleType;

    // Static variable
    static int totalVehicles = 0;

    // Constructor
    RentalVehicle(String registrationNumber, String vehicleType) {

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    // Static method
    static void displayTotalVehicles() {

        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    // Static method to compare categories
    static boolean compareCategory(RentalVehicle v1, RentalVehicle v2) {

        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class Vehicle {

    public static void main(String[] args) {

        RentalVehicle v1 = new RentalVehicle("TN01AB1234", "Car");
        RentalVehicle v2 = new RentalVehicle("TN02CD5678", "Bike");
        RentalVehicle v3 = new RentalVehicle("TN03EF9012", "Car");
        RentalVehicle v4 = new RentalVehicle("TN04GH3456", "Bus");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        v4.displayDetails();

        RentalVehicle.displayTotalVehicles();

        System.out.println("V1 and V2 Same Category: " +
                RentalVehicle.compareCategory(v1, v2));

        System.out.println("V1 and V3 Same Category: " +
                RentalVehicle.compareCategory(v1, v3));
    }
}
