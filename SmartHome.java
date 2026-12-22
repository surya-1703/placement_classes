
abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void displayDetails() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Light is switched ON");
        System.out.println("Light is glowing");
    }
}

class Fan extends Device {

    Fan(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is switched ON");
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is switched ON");
        System.out.println("Cooling started");
    }
}

public class SmartHome {

    public static void main(String[] args) {

        Light l1 = new Light(101);

        Fan f1 = new Fan(102);

        AirConditioner a1 = new AirConditioner(103);

        System.out.println("LIGHT DETAILS");
        l1.displayDetails();
        l1.switchOn();
        l1.switchOff();

        System.out.println("\nFAN DETAILS");
        f1.displayDetails();
        f1.switchOn();
        f1.switchOff();

        System.out.println("\nAIR CONDITIONER DETAILS");
        a1.displayDetails();
        a1.switchOn();
        a1.switchOff();
    }
}