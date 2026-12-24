package service;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.Patient;
public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();
    public void registerFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee cannot be negative");
    }
    public void book(Appointment candidate) {
        for (Appointment current : appointments) {
            if (current.getDoctorId().equals(candidate.getDoctorId())
                    && current.getDate().equals(candidate.getDate())
                    && current.getTime().equals(candidate.getTime()))
                throw new IllegalArgumentException("Doctor slot conflict");
        }
        appointments.add(candidate);
    }
    public int getAppointmentCount() { return appointments.size(); }
}