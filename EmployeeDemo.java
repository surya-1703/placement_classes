class Employee {

    int employeeId;
    String name;
    double salary;

    // Static variables
    static int nextId = 1001;
    static int employeeCount = 0;

    // Constructor
    Employee(String name, double salary) {

        employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        employeeCount++;
    }

    // Static method to display total employees
    static void displayCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }
}

public class EmployeeDemo {

    public static void main(String[] args) {

        // Creating five employee objects
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Charan", 35000);
        Employee e4 = new Employee("Deepak", 40000);
        Employee e5 = new Employee("Kumar", 45000);

        System.out.println("EMPLOYEE DETAILS");
        System.out.println("--------------------");

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        // Calling static method using class name
        Employee.displayCount();
    }
}