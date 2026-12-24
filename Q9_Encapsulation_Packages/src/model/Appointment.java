package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private final String id;
    private final Doctor doctor;
    private final Patient patient;
    private final LocalDate date;
    private final LocalTime time;

    public Appointment(String id, Doctor doctor, Patient patient,
                       LocalDate date, LocalTime time) {
        if (id == null || id.isBlank() || doctor == null || patient == null
                || date == null || time == null)
            throw new IllegalArgumentException("Invalid appointment details");
        this.id = id.trim();
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.time = time;
    }

    public String getDoctorId() { return doctor.getId(); }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public Patient getPatient() { return patient; }
}
