package app;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import model.Patient;
import model.Doctor;
import model.Appointment;
import model.Bill;
import service.AppointmentService;

public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient("P101", "Anu", 25);
        Doctor doctor = new Doctor("D1", "Dr. Kumar", new BigDecimal("300.00"));
        AppointmentService service = new AppointmentService();

        Appointment first = new Appointment("A1", doctor, patient,
                LocalDate.of(2027, 1, 5), LocalTime.of(9, 0));
        service.book(first);
        System.out.println("Appointments booked: " + service.getAppointmentCount());

        Bill bill = new Bill("B1", first, doctor.getConsultationFee(),
                new BigDecimal("0.00"));
        System.out.println("Bill total: Rs. " + bill.calculateTotal());

        try {
            service.book(new Appointment("A2", doctor, patient,
                    LocalDate.of(2027, 1, 5), LocalTime.of(9, 0)));
        } catch (IllegalArgumentException ex) {
            System.out.println("Conflict rejected: " + ex.getMessage());
        }

        try {
            new Doctor("D2", "Dr. Invalid", new BigDecimal("-1.00"));
        } catch (IllegalArgumentException ex) {
            System.out.println("Negative fee rejected: " + ex.getMessage());
        }

        try {
            new Patient(" ", "Invalid", 25);
        } catch (IllegalArgumentException ex) {
            System.out.println("Blank ID rejected: " + ex.getMessage());
        }
    }
}
