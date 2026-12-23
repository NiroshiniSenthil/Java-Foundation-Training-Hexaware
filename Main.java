enum VisitType {
    OUTPATIENT,
    INPATIENT,
    EMERGENCY }

class Patient {
    String name;

    Patient(String name) {
        this.name = name;
    }
}

class Doctor {
    String name;

    Doctor(String name) {
        this.name = name;
    }
}

abstract class Visit {
    private final String visitId;   // immutable
    VisitType type;
    Patient patient;                // HAS-A
    Doctor doctor;                  // HAS-A

    Visit(String visitId, VisitType type, Patient patient, Doctor doctor) {
        this.visitId = visitId;
        this.type = type;
        this.patient = patient;
        this.doctor = doctor;
    }

    String getVisitId() {
        return visitId;
    }

    abstract double calculateBill();


    double calculateBill(double discount) {
        return calculateBill() - discount;
    }
}

class OutPatientVisit extends Visit {
    OutPatientVisit(String id, Patient p, Doctor d) {
        super(id, VisitType.OUTPATIENT, p, d);
    }

    @Override
    double calculateBill() {
        return 500;
    }
}

class InPatientVisit extends Visit {
    int days;

    InPatientVisit(String id, Patient p, Doctor d, int days) {
        super(id, VisitType.INPATIENT, p, d);
        this.days = days;
    }

    @Override
    double calculateBill() {
        return days * 2000;
    }
}

class EmergencyVisit extends Visit {
    EmergencyVisit(String id, Patient p, Doctor d) {
        super(id, VisitType.EMERGENCY, p, d);
    }

    @Override
    double calculateBill() {
        return 1000 + 1500;
    }
}

public class Main {
    public static void main(String[] args) {
        Visit[] visits = {
                new OutPatientVisit("V001", new Patient("Arun"), new Doctor("Dr. Kumar")),
                new InPatientVisit("V002", new Patient("Priya"), new Doctor("Dr. Meena"), 3),
                new EmergencyVisit("V003", new Patient("Ravi"), new Doctor("Dr. John"))
        };

        System.out.println("Bill Summary");
        for (Visit v : visits) {
            System.out.println(v.getVisitId() + " " + v.type + " " + v.patient.name
                    + " " + v.doctor.name + " Bill: " + v.calculateBill());
        }

        System.out.println("\nV002 after discount: " + visits[1].calculateBill(500));


        String[] departments = {"Cardiology", "Orthopedics"};
        double[][] totals = {
                {50000, 60000, 55000},
                {40000, 45000, 42000}
        };

        System.out.println("\nDepartment Totals");
        for (int i = 0; i < totals.length; i++) {
            double sum = 0;
            for (double amount : totals[i]) {
                sum += amount;
            }
            System.out.println(departments[i] + ": " + sum);
        }
    }
}