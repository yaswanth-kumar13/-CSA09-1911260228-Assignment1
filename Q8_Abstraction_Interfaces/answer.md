# Q8 – Introduce Abstraction and Interfaces (4 Marks)

## 1. Abstract class
An abstract class `Patient` is appropriate because every patient has common identity and validation, but priority calculation can vary by patient category.

```java
abstract class Patient {
    private final String patientId;
    protected Patient(String patientId) {
        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Patient ID required");
        this.patientId = patientId;
    }
    public String getPatientId() { return patientId; }
    public abstract int calculatePriority();
}
```

An abstract class cannot be instantiated directly. Its subclasses must implement the abstract method unless they are also abstract.

## 2. Interfaces
An interface describes a capability rather than a shared state.

```java
interface Notifiable {
    void sendNotification(String message);
    default void sendBookingConfirmation() {
        sendNotification("Your appointment is confirmed.");
    }
}

interface Payable {
    void pay(java.math.BigDecimal amount);
    static boolean isValidAmount(java.math.BigDecimal amount) {
        return amount != null && amount.signum() >= 0;
    }
}
```

A class may implement more than one interface:

```java
class PatientPortal implements Notifiable, Payable {
    public void sendNotification(String message) {
        System.out.println(message);
    }
    public void pay(java.math.BigDecimal amount) {
        if (!Payable.isValidAmount(amount))
            throw new IllegalArgumentException("Invalid payment");
        System.out.println("Payment recorded: " + amount);
    }
}
```

## 3. Why these abstractions?
Patient captures common identity and requires each patient type to calculate priority. Notifiable and Payable describe independent capabilities. A patient portal can therefore send messages and accept payments without inheriting unrelated implementation from a single parent class.

## 4. Conclusion
Abstract classes model shared identity and required specialised behaviour. Interfaces model capabilities and allow a class to implement multiple contracts. The default method provides reusable confirmation behaviour, while the static method validates payment amounts.
