
class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    // Overriding the parent method
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20)
                           + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    // Overriding the parent method
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    // Overriding the parent method
    public double calculateSalary() {
        return 12000;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Employee e;

        PermanentEmployee p =
            new PermanentEmployee(101, "Arun", 30000);

        ContractEmployee c =
            new ContractEmployee(102, "Bala", 20, 1000);

        Intern i =
            new Intern(103, "Kumar");

        e = p;
        System.out.println("Permanent Salary: " + e.calculateSalary());

        e = c;
        System.out.println("Contract Salary: " + e.calculateSalary());

        e = i;
        System.out.println("Intern Salary: " + e.calculateSalary());
    }
}

