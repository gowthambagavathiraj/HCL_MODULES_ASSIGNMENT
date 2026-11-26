import java.util.Scanner;

// Abstract base class representing a hospital doctor
abstract class Doctor {
    protected double consultationCharge;

    public Doctor(double consultationCharge) {
        this.consultationCharge = consultationCharge;
    }

    public abstract String getDoctorType();

    // Base implementation includes only the consultation charge
    public double calculateTotalBill(double testCharges) {
        return consultationCharge;
    }
}

// General Physician with consultation charge 500.0
class GeneralPhysician extends Doctor {
    public GeneralPhysician() {
        super(500.0);
    }

    @Override
    public String getDoctorType() {
        return "General Physician";
    }
}

// Specialist with consultation charge 1000.0
class Specialist extends Doctor {
    public Specialist() {
        super(1000.0);
    }

    @Override
    public String getDoctorType() {
        return "Specialist";
    }
}

// Emergency Doctor with consultation charge 1500.0 plus test charges
class EmergencyDoctor extends Doctor {
    public EmergencyDoctor() {
        super(1500.0);
    }

    @Override
    public String getDoctorType() {
        return "Emergency Doctor";
    }

    @Override
    public double calculateTotalBill(double testCharges) {
        return consultationCharge + testCharges;
    }
}

public class Q9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int doctorType = scanner.nextInt();
        double testCharges = scanner.nextDouble();

        // Abstract class reference used for runtime polymorphism
        Doctor doctor;

        if (doctorType == 1) {
            doctor = new GeneralPhysician();
        } else if (doctorType == 2) {
            doctor = new Specialist();
        } else if (doctorType == 3) {
            doctor = new EmergencyDoctor();
        } else {
            System.out.println("Invalid doctor type.");
            scanner.close();
            return;
        }

        System.out.println("Doctor Type: " + doctor.getDoctorType());
        System.out.printf("Consultation Charge: %.2f%n", doctor.consultationCharge);
        System.out.printf("Test Charges: %.2f%n", testCharges);
        System.out.printf("Total Bill: %.2f%n", doctor.calculateTotalBill(testCharges));

        scanner.close();
    }
}
