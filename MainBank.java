
class BankAccount {

    // Instance variables
    int accountNumber;
    double balance;

    // Static variable
    static double interestRate = 6.0;

    // Constructor
    BankAccount(int accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");

        System.out.println();
    }

    // Static method to change interest rate
    static void changeInterestRate(double newRate) {

        interestRate = newRate;

        System.out.println("Interest Rate Updated to: " + interestRate + "%");
    }

    // Static method to calculate interest
    static double calculateInterest(double balance) {

        return (balance * interestRate) / 100;
    }
}

public class MainBank {

    public static void main(String[] args) {

        // Creating three bank account objects

        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);
        BankAccount a3 = new BankAccount(1003, 30000);

        // Displaying account details

        System.out.println("Before Interest Rate Change");

        a1.displayDetails();
        a2.displayDetails();
        a3.displayDetails();

        // Calculating interest before rate change

        System.out.println("Interest Before Revision:");

        System.out.println("Account 1001: " +
                BankAccount.calculateInterest(a1.balance));

        System.out.println("Account 1002: " +
                BankAccount.calculateInterest(a2.balance));

        // Changing common interest rate

        System.out.println();

        BankAccount.changeInterestRate(8.0);

        // Displaying updated account details

        System.out.println("\nAfter Interest Rate Change");

        a1.displayDetails();
        a2.displayDetails();
        a3.displayDetails();

        // Calculating interest after rate change

        System.out.println("Interest After Revision:");

        System.out.println("Account 1001: " +
                BankAccount.calculateInterest(a1.balance));

        System.out.println("Account 1002: " +
                BankAccount.calculateInterest(a2.balance));

        System.out.println("Account 1003: " +
                BankAccount.calculateInterest(a3.balance));
    }
}
