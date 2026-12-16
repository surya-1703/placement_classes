class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);

        this.rollNumber = rollNumber;
        this.department = department;
    }

    void display() {
        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNumber, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } 
        else if (cgpa >= 7) {
            return "First Class";
        } 
        else {
            return "Pass";
        }
    }

    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());

        System.out.println("----------------------");
    }
}

public class StudentResult {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
            "Arun", 22, 101, "IT", 9.2, "Artificial Intelligence"
        );

        GraduateStudent s2 = new GraduateStudent(
            "Bala", 23, 102, "CSE", 7.8, "Cloud Computing"
        );

        GraduateStudent s3 = new GraduateStudent(
            "Kiran", 22, 103, "ECE", 6.5, "IoT Applications"
        );

        System.out.println("STUDENT 1");
        s1.display();

        System.out.println("STUDENT 2");
        s2.display();

        System.out.println("STUDENT 3");
        s3.display();
    }
}