# Q9 – Apply Encapsulation, Packages and Validation (6 Marks)

## 1. Package structure

```text
src/
  model/
    Patient.java
    Doctor.java
    Appointment.java
    Bill.java
  service/
    AppointmentService.java
    QueueService.java
    BillingService.java
  app/
    Main.java
```

The model package contains domain objects, service contains business operations, and app contains the program entry point.

## 2. Access modifiers

| Member | Access | Reason |
|---|---|---|
| Model fields | private | Prevent direct invalid changes |
| Validated constructors | public | Permit safe object creation |
| Getters | public | Controlled read access |
| Update methods | public with validation | Permit only valid changes |
| Internal helper methods | private | Keep implementation details hidden |
| Subclass extension points | protected | Allow intended subclass access |
| Package-only helper | default/package-private | Restrict use to its package |

## 3. Validation examples

```java
public void setAge(int age) {
    if (age < 1 || age > 120) {
        throw new IllegalArgumentException("Age must be between 1 and 120");
    }
    this.age = age;
}

public void setPatientId(String patientId) {
    if (patientId == null || patientId.isBlank()) {
        throw new IllegalArgumentException("Patient ID cannot be blank");
    }
    this.patientId = patientId.trim();
}

public void setConsultationFee(BigDecimal fee) {
    if (fee == null || fee.signum() < 0) {
        throw new IllegalArgumentException("Fee cannot be negative");
    }
    this.consultationFee = fee;
}
```

AppointmentService checks that a doctor has no active appointment at the same date and time before confirming a booking. The check and booking should be performed atomically in a database-backed system to avoid race conditions.

## 4. How encapsulation protects state
Private fields prevent other classes from changing an object's state directly. Public methods validate incoming values before updating fields. This keeps IDs non-blank, ages within the allowed range, fees non-negative and appointments conflict-free. Separating model and service packages also prevents unrelated UI code from implementing business rules inconsistently.

## 5. Conclusion
Packages organise the application by responsibility. Access modifiers limit visibility, and validated methods protect the object from inconsistent state.
