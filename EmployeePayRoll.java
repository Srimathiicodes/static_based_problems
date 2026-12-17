
class Employee {

    // Instance variables
    int employeeId;
    String name;
    double salary;

    // Static variables
    static int totalEmployees = 0;
    static int nextId = 1001;

    // Constructor
    Employee(String name, double salary) {

        employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    // Static method
    static void displayTotalEmployees() {

        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class EmployeePayRoll {

    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Kumar", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Ravi", 32000);

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        Employee.displayTotalEmployees();
    }
}
