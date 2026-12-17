
class Student {

    // Instance variables
    int studentId;
    String name;

    // Static variable
    static int totalStudents = 0;

    // Constructor
    Student(int studentId, String name) {

        this.studentId = studentId;
        this.name = name;

        totalStudents++;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    // Static method
    static void getTotalStudents() {

        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating four student objects

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Divya");

        // Displaying individual details

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        // Accessing static method without object

        Student.getTotalStudents();
    }
}
