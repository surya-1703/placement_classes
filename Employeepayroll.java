
class Employee {

    int id;
    String name;
    double basicSalary;

    // Default Constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }

    // Parameterized Constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Display Employee Details
    void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

// Child Class
class Manager extends Employee {

    double bonusPercentage;
    int teamSize;

    // Default Constructor
    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    // Parameterized Constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);

        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    // Calculate and Display Salary
    void calculateSalary() {

        double bonus = basicSalary * bonusPercentage / 100;
        double totalSalary = basicSalary + bonus;

        displayEmployee();

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Bonus Amount: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}

// Main Class
public class Employeepayroll {

    public static void main(String[] args) {

        // Manager with Full Details
        Manager m1 = new Manager(101, "Surya", 50000, 10, 5);

        System.out.println("===== MANAGER 1 =====");
        m1.calculateSalary();

        // Manager without Details
        Manager m2 = new Manager();

        System.out.println("\n===== MANAGER 2 =====");
        m2.calculateSalary();
    }
}