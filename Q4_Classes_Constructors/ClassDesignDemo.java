class Patient {
    private final String id, name;
    private final int age;
    Patient(String id, String name) { this(id, name, 18); }
    Patient(String id, String name, int age) {
        if (id == null || id.isBlank() || name == null || name.isBlank() || age < 1)
            throw new IllegalArgumentException("Invalid patient details");
        this.id = id; this.name = name; this.age = age;
    }
    String getName() { return name; }
    int getAge() { return age; }
}
class SeniorPatient extends Patient {
    SeniorPatient(String id, String name, int age) {
        super(id, name, age);
        if (age < 60) throw new IllegalArgumentException("Age must be 60 or above");
    }
}
class Doctor {
    private final String id, name, speciality;
    private final double fee;
    Doctor(String id, String name, String speciality, double fee) {
        if (id == null || id.isBlank() || fee < 0) throw new IllegalArgumentException("Invalid doctor");
        this.id=id; this.name=name; this.speciality=speciality; this.fee=fee;
    }
    double getFee() { return fee; }
    String getName() { return name; }
}
class Appointment {
    private final String id; private final Patient patient; private final Doctor doctor;
    Appointment(String id, Patient patient, Doctor doctor) {
        if (id == null || id.isBlank() || patient == null || doctor == null)
            throw new IllegalArgumentException("Invalid appointment");
        this.id=id; this.patient=patient; this.doctor=doctor;
    }
    Patient getPatient() { return patient; }
    Doctor getDoctor() { return doctor; }
}
class Bill {
    private final String id; private final Appointment appointment; private final double fee;
    Bill(String id, Appointment appointment, double fee) {
        if (id == null || id.isBlank() || appointment == null || fee < 0)
            throw new IllegalArgumentException("Invalid bill");
        this.id=id; this.appointment=appointment; this.fee=fee;
    }
    double calculateTotal() { return fee; }
}
public class ClassDesignDemo {
    public static void main(String[] args) {
        Patient patient = new Patient("P101", "Anu", 25);
        SeniorPatient senior = new SeniorPatient("P102", "Meena", 67);
        Doctor doctor = new Doctor("D101", "Dr. Kumar", "General Medicine", 300.0);
        Appointment appointment = new Appointment("A101", patient, doctor);
        Bill bill = new Bill("B101", appointment, doctor.getFee());
        System.out.println(patient.getName() + " and " + senior.getName());
        System.out.println("Appointment patient: " + appointment.getPatient().getName());
        System.out.println("Bill total: Rs. " + bill.calculateTotal());
    }
}