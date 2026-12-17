
class ElectricityConsumer {

    // Instance variables
    int consumerNumber;
    double units;

    // Static variable
    static double pricePerUnit = 5.50;

    // Constructor
    ElectricityConsumer(int consumerNumber, double units) {

        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Price Per Unit: " + pricePerUnit);
        System.out.println("Bill Amount: " + calculateBill(units));
        System.out.println();
    }

    // Static method to change rate
    static void changeRate(double newRate) {

        pricePerUnit = newRate;

        System.out.println("Updated Price Per Unit: " + pricePerUnit);
    }

    // Static method to calculate bill
    static double calculateBill(double units) {

        return units * pricePerUnit;
    }
}

public class Electricity{

    public static void main(String[] args) {

        ElectricityConsumer c1 = new ElectricityConsumer(101, 100);
        ElectricityConsumer c2 = new ElectricityConsumer(102, 200);
        ElectricityConsumer c3 = new ElectricityConsumer(103, 150);

        System.out.println("Before Rate Change");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        ElectricityConsumer.changeRate(7.00);

        System.out.println("\nAfter Rate Change");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        System.out.println("Bill for 250 Units: " +
                ElectricityConsumer.calculateBill(250));
    }
}
