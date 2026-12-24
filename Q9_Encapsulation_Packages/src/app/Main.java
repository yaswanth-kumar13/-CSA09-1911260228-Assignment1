package app;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import model.Patient;
import model.Appointment;
import service.AppointmentService;
public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient("P101", "Anu", 25);
        AppointmentService service = new AppointmentService();
        service.registerFee(new BigDecimal("300.00"));
        Appointment first = new Appointment("A1", "D1", patient,
                LocalDate.of(2027, 1, 5), LocalTime.of(9, 0));
        service.book(first);
        System.out.println("Appointments booked: " + service.getAppointmentCount());
        try {
            service.book(new Appointment("A2", "D1", patient,
                    LocalDate.of(2027, 1, 5), LocalTime.of(9, 0)));
        } catch (IllegalArgumentException ex) {
            System.out.println("Conflict rejected: " + ex.getMessage());
        }
    }
}