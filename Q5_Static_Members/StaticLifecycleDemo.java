public class StaticLifecycleDemo {
    static class TokenCounter {
        private static int nextToken = 1;
        static int issue() { return nextToken++; }
    }
    static class Patient {
        private static int registeredCount = 0;
        Patient() { registeredCount++; }
        static int getRegisteredCount() { return registeredCount; }
    }
    public static void main(String[] args) {
        System.out.println("Tokens: " + TokenCounter.issue() + ", " + TokenCounter.issue());
        Patient first = new Patient();
        Patient second = new Patient();
        System.out.println("Registered patients: " + Patient.getRegisteredCount());
        first = null; // the object may now be eligible for garbage collection
        System.out.println("Second patient remains reachable: " + (second != null));
        System.out.println("Static counters are JVM-wide, not shared across separate branches/servers.");
    }
}