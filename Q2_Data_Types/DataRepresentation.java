import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class DataRepresentation {
    public static void main(String[] args) {
        String patientId = "P001";
        int age = 65;
        long tokenNumber = 1001L;
        LocalDate appointmentDate = LocalDate.of(2027, 1, 5);
        LocalTime appointmentTime = LocalTime.of(9, 30);
        BigDecimal consultationFee = new BigDecimal("450.00");
        boolean paid = false;
        String consultationMode = "IN_PERSON";

        String[][] doctors = {
            {"D101", "Dr. Arun", "General Medicine"},
            {"D102", "Dr. Priya", "Cardiology"}
        };
        String[][] waitingLists = {
            {"P001", "P003"},
            {"P002"}
        };

        if (patientId.isBlank() || age < 1 || consultationFee.signum() < 0) {
            throw new IllegalArgumentException("Invalid patient or fee data");
        }

        System.out.println("Patient: " + patientId + ", age " + age);
        System.out.println("Token: " + tokenNumber + ", paid: " + paid);
        System.out.println("Appointment: " + appointmentDate + " " + appointmentTime);
        System.out.println("Mode: " + consultationMode + ", fee: Rs. " + consultationFee);
        System.out.println("Doctors: " + doctors.length + ", waiting lists: " + waitingLists.length);
    }
}