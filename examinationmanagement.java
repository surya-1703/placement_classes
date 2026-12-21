
// Base class
class Examination {

    void calculateResult() {
        System.out.println("General Examination Result");
    }

    // Static method
    static void examType() {
        System.out.println("General Examination");
    }

    // Overloaded method
    void displayResult(int marks) {
        System.out.println("Total Marks: " + marks);
    }

    void displayResult(double marks) {
        System.out.println("Total Marks: " + marks);
    }
}

// Derived class 1
class TheoryExamination extends Examination {

    int written = 80;
    int internal = 90;

    @Override
    void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);

        System.out.println("Theory Examination Result: " + result);
    }

    // Static method hiding
    static void examType() {
        System.out.println("Theory Examination");
    }
}

// Derived class 2
class PracticalExamination extends Examination {

    int practical = 85;
    int viva = 90;

    @Override
    void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);

        System.out.println("Practical Examination Result: " + result);
    }
}

// Derived class 3
class ProjectExamination extends Examination {

    int project = 90;
    int presentation = 80;

    @Override
    void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);

        System.out.println("Project Examination Result: " + result);
    }
}

// Main class
public class examinationmanagement {

    public static void main(String[] args) {

        // Creating objects using base class reference
        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination();
        exams[1] = new PracticalExamination();
        exams[2] = new ProjectExamination();

        // Runtime polymorphism
        System.out.println("EXAMINATION RESULTS");

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }

        // Method hiding demonstration
        System.out.println("\nMETHOD HIDING");

        Examination e = new TheoryExamination();

        e.examType();
        TheoryExamination.examType();

        // Compile-time method selection
        System.out.println("\nMETHOD OVERLOADING");

        e.displayResult(85);
        e.displayResult(85.5);

        // Runtime polymorphism demonstration
        System.out.println("\nDYNAMIC METHOD DISPATCH");

        Examination obj = new TheoryExamination();

        obj.calculateResult();
    }
}
