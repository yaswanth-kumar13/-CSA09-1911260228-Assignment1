public class ProblemAnalysis {
    public static void main(String[] args) {
        System.out.println("COMMUNITY HEALTH-CENTRE SYSTEM ANALYSIS");
        System.out.println("Inputs: patient details, doctor, date, time, mode, payment");
        System.out.println("Outputs: registration, token, appointment, bill, daily summary");
        System.out.println("\nCandidate classes and responsibilities:");
        describe("Patient", "Stores patient identity, name, age and emergency status");
        describe("Doctor", "Stores speciality, consultation fee and schedule");
        describe("Appointment", "Connects one patient, one doctor and a time slot");
        describe("QueueManager", "Selects waiting patients by priority and FIFO order");
        describe("Bill", "Calculates consultation amount and subsidy");
        describe("HealthCentre", "Coordinates registration, booking and daily summary");
        System.out.println("\nRules: unique patient IDs; no active doctor/time conflicts;");
        System.out.println("priority: emergency > senior citizen > ordinary; FIFO within priority.");
    }
    private static void describe(String name, String responsibility) {
        System.out.println("- " + name + ": " + responsibility);
    }
}