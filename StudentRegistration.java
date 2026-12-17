class Student {

    // Static variable shared by all student objects
    static int totalStudents = 0;

    // Instance variables
    int studentId;
    String name;

    // Constructor
    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;

        // Automatically increases whenever an object is created
        totalStudents++;
    }

    // Display student details
    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("----------------------");
    }

    // Static method to retrieve total registrations
    static void displayTotal() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class StudentRegistration {
    public static void main(String[] args) {

        // Creating four student objects
        Student s1 = new Student(101, "Surya");
        Student s2 = new Student(102, "Arun");
        Student s3 = new Student(103, "Kavin");
        Student s4 = new Student(104, "Rahul");

        // Displaying individual student details
        s1.display();
        s2.display();
        s3.display();
        s4.display();

        // Calling static method without creating an object
        Student.displayTotal();
    }
}