import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ControlFlowDemo {
    static class Slot {
        LocalTime time; boolean available;
        Slot(String time, boolean available) {
            this.time = LocalTime.parse(time); this.available = available;
        }
    }
    static class Patient {
        String name; int priority; int token;
        Patient(String name, int priority, int token) {
            this.name = name; this.priority = priority; this.token = token;
        }
    }
    static Slot allocate(List<Slot> slots, List<LocalTime> booked) {
        if (slots == null || booked == null) return null;
        for (Slot slot : slots) {
            if (!slot.available) continue;
            boolean conflict = false;
            for (LocalTime time : booked) {
                if (slot.time.equals(time)) { conflict = true; break; }
            }
            if (!conflict) return slot;
        }
        return null;
    }
    static Patient nextPatient(List<Patient> queue) {
        if (queue == null || queue.isEmpty()) return null;
        queue.sort(Comparator.comparingInt((Patient p) -> p.priority).reversed()
                             .thenComparingInt(p -> p.token));
        return queue.remove(0);
    }
    public static void main(String[] args) {
        List<Slot> slots = new ArrayList<>();
        slots.add(new Slot("09:00", false));
        slots.add(new Slot("09:30", true));
        Slot chosen = allocate(slots, List.of(LocalTime.parse("09:30")));
        System.out.println("Allocated slot: " + (chosen == null ? "NONE" : chosen.time));
        List<Patient> queue = new ArrayList<>(List.of(
            new Patient("Ordinary", 1, 103),
            new Patient("Emergency", 3, 105),
            new Patient("Senior", 2, 101)));
        Patient next = nextPatient(queue);
        System.out.println("Next patient: " + (next == null ? "NONE" : next.name));
    }
}