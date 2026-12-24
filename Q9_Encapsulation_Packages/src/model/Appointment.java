package model;
import java.time.LocalDate;
import java.time.LocalTime;
public class Appointment {
    private final String id, doctorId;
    private final Patient patient;
    private final LocalDate date;
    private final LocalTime time;
    public Appointment(String id, String doctorId, Patient patient, LocalDate date, LocalTime time) {
        if (id == null || id.isBlank() || doctorId == null || doctorId.isBlank()
                || patient == null || date == null || time == null)
            throw new IllegalArgumentException("Invalid appointment details");
        this.id=id; this.doctorId=doctorId; this.patient=patient; this.date=date; this.time=time;
    }
    public String getDoctorId() { return doctorId; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public Patient getPatient() { return patient; }
}