
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine starting");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

// Petrol Car
class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Petrol Car");
    }
}

// Electric Car
class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 6.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Electric Car");
    }
}

// Hybrid Car
class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric systems activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Hybrid Car");
    }
}

// Main Class
public class VehicleDemo {

    public static void main(String[] args) {

        Vehicle v;

        PetrolCar p = new PetrolCar();
        ElectricCar e = new ElectricCar();
        HybridCar h = new HybridCar();

        // Petrol Car
        v = p;

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        // Electric Car
        v = e;

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        // Hybrid Car
        v = h;

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre equivalent");
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}
