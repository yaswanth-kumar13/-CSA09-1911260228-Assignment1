class BasePatient {
    private final String id, name;
    BasePatient(String id, String name) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid patient");
        this.id=id; this.name=name;
    }
    String getName() { return name; }
    int calculatePriority() { return 1; }
}
class WalkInPatient extends BasePatient {
    WalkInPatient(String id, String name) { super(id, name); }
}
class AppointmentPatient extends BasePatient {
    AppointmentPatient(String id, String name) { super(id, name); }
    @Override int calculatePriority() { return 2; }
}
class EmergencyPatient extends BasePatient {
    EmergencyPatient(String id, String name) { super(id, name); }
    @Override int calculatePriority() { return 3; }
}
public class InheritanceDemo {
    public static void main(String[] args) {
        BasePatient[] patients = {
            new WalkInPatient("P1", "Arun"),
            new AppointmentPatient("P2", "Bala"),
            new EmergencyPatient("P3", "Charu")
        };
        for (BasePatient patient : patients)
            System.out.println(patient.getName() + " priority=" + patient.calculatePriority());
    }
}