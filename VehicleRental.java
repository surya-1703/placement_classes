class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle Constructor");
    }

    Vehicle(String reg, String brand, double rent) {
        this.registrationNumber = reg;
        this.brand = brand;
        this.rentPerDay = rent;

        System.out.println("Vehicle Created");
    }

    Vehicle(Vehicle v) {
        this(v.registrationNumber, v.brand, v.rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Constructor");
    }

    Car(String reg, String brand, double rent,
        int seats, boolean ac) {

        super(reg, brand, rent);

        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Rent: " + calculateRent(days));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Car c1 = new Car("TN45AB1234", "Hyundai", 1500, 5, true);

        System.out.println("\nCar Details:");
        c1.display(3);

        System.out.println("\nCopied Car:");

        Car c2 = new Car(c1);
        c2.display(2);
    }
}