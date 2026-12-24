package service;

import java.util.ArrayList;
import java.util.List;
import model.Appointment;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();

    public void book(Appointment candidate) {
        if (candidate == null)
            throw new IllegalArgumentException("Appointment is required");

        for (Appointment current : appointments) {
            if (current.getDoctorId().equals(candidate.getDoctorId())
                    && current.getDate().equals(candidate.getDate())
                    && current.getTime().equals(candidate.getTime())) {
                throw new IllegalArgumentException("Doctor slot conflict");
            }
        }
        appointments.add(candidate);
    }

    public int getAppointmentCount() { return appointments.size(); }
}
