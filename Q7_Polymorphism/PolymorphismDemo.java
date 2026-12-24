import java.util.Objects;
class QueuePatient {
    private final String id;
    QueuePatient(String id) { this.id = id; }
    int calculatePriority() { return 1; }
    void register(String name) { System.out.println("Registered " + name); }
    void register(String name, int age) { System.out.println("Registered " + name + ", age " + age); }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof QueuePatient)) return false;
        return Objects.equals(id, ((QueuePatient) other).id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
class SeniorQueuePatient extends QueuePatient {
    SeniorQueuePatient(String id) { super(id); }
    @Override int calculatePriority() { return 2; }
}
class EmergencyQueuePatient extends QueuePatient {
    EmergencyQueuePatient(String id) { super(id); }
    @Override int calculatePriority() { return 3; }
}
public class PolymorphismDemo {
    public static void main(String[] args) {
        QueuePatient[] queue = { new QueuePatient("P1"),
            new SeniorQueuePatient("P2"), new EmergencyQueuePatient("P3") };
        for (QueuePatient patient : queue)
            System.out.println("Priority=" + patient.calculatePriority());
        queue[0].register("Arun");
        queue[0].register("Arun", 25);
        System.out.println("Equal IDs: " + queue[0].equals(new QueuePatient("P1")));
    }
}