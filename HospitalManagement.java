abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: Rs." + calculateCharge());
    }
}

class Inpatient extends Patient {

    double roomCharge;
    double treatmentCharge;
    int days;

    Inpatient(int patientId, String name, double roomCharge,
              double treatmentCharge, int days) {
        super(patientId, name);
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
        this.days = days;
    }

    @Override
    double calculateCharge() {
        return (roomCharge * days) + treatmentCharge;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineCharge;

    Outpatient(int patientId, String name, double consultationFee,
               double medicineCharge) {
        super(patientId, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateCharge() {
        return consultationFee + medicineCharge;
    }
}

public class HospitalManagement {

    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(101, "Arun", 2000, 5000, 3);

        Outpatient p2 = new Outpatient(102, "Priya", 500, 1000);

        System.out.println("INPATIENT DETAILS");
        p1.displayDetails();

        System.out.println("\nOUTPATIENT DETAILS");
        p2.displayDetails();
    }
}
