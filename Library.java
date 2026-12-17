
class LibraryBook {

    // Instance variables
    String ISBN;
    String title;
    String author;

    // Static variable
    static int totalBooks = 0;

    // Static block
    static {

        System.out.println("Library Management System is Ready");
    }

    // Constructor
    LibraryBook(String ISBN, String title, String author) {

        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    // Instance method
    void displayDetails() {

        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Static method
    static void displayTotalBooks() {

        System.out.println("Total Books: " + totalBooks);
    }
}

public class Library {

    public static void main(String[] args) {

        LibraryBook b1 = new LibraryBook("ISBN101", "Java Programming", "James");
        LibraryBook b2 = new LibraryBook("ISBN102", "Python Basics", "Guido");
        LibraryBook b3 = new LibraryBook("ISBN103", "C Programming", "Dennis");
        LibraryBook b4 = new LibraryBook("ISBN104", "Web Development", "John");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
        b4.displayDetails();

        LibraryBook.displayTotalBooks();
    }
}
