abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void displayDetails(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: Rs." + rentalRate);
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Charge: Rs." + calculateRental(days));
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VechicleRental {

    public static void main(String[] args) {

        Car c1 = new Car("TN45AB1234", 2000);

        Bike b1 = new Bike("TN45CD5678", 500);

        System.out.println("CAR RENTAL DETAILS");
        c1.displayDetails(3);

        System.out.println("\nBIKE RENTAL DETAILS");
        b1.displayDetails(3);
    }
}
