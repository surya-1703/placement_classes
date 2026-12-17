class Book {

    String ISBN;
    String title;
    String author;

    // Static variable
    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Book Management System is Ready!");
        System.out.println();
    }

    // Constructor
    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Static method to display total books
    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class Library {

    public static void main(String[] args) {

        // Creating book objects
        Book b1 = new Book("ISBN101", "Java Programming", "James Gosling");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido van Rossum");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis Ritchie");
        Book b4 = new Book("ISBN104", "Web Development", "Jon Duckett");

        // Display book details
        System.out.println("BOOK DETAILS");
        System.out.println("----------------");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        // Display total book count without object
        Book.displayTotalBooks();
    }
}