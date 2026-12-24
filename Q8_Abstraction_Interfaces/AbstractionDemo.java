import java.math.BigDecimal;
abstract class AbstractPatient {
    private final String id;
    AbstractPatient(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID required");
        this.id = id;
    }
    String getId() { return id; }
    abstract int calculatePriority();
}
interface Notifiable {
    void notifyPatient(String message);
    default void sendConfirmation() { notifyPatient("Appointment confirmed"); }
}
interface Payable {
    void pay(BigDecimal amount);
    static boolean valid(BigDecimal amount) { return amount != null && amount.signum() >= 0; }
}
class RegularPatient extends AbstractPatient {
    RegularPatient(String id) { super(id); }
    @Override int calculatePriority() { return 1; }
}
class PatientPortal implements Notifiable, Payable {
    public void notifyPatient(String message) { System.out.println(message); }
    public void pay(BigDecimal amount) {
        if (!Payable.valid(amount)) throw new IllegalArgumentException("Invalid amount");
        System.out.println("Payment received: Rs. " + amount);
    }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        AbstractPatient patient = new RegularPatient("P101");
        PatientPortal portal = new PatientPortal();
        portal.sendConfirmation();
        portal.pay(new BigDecimal("250.00"));
        System.out.println("Patient " + patient.getId() + " priority=" + patient.calculatePriority());
    }
}