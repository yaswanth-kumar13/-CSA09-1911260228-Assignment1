# Q4 – Design Classes, Objects and Constructors (4 Marks)

## 1. Class design

| Class | Fields | Methods |
|---|---|---|
| Patient | patientId, name, age | getPatientId(), getName(), getAge(), isSeniorCitizen() |
| Doctor | doctorId, name, speciality, baseFee | isAvailable(), getBaseFee() |
| Appointment | appointmentId, patient, doctor, date, time, mode, status | book(), cancel() |
| Bill | billId, appointment, consultationFee, subsidy, paid | calculateTotal(), markPaid() |

An Appointment has one Patient and one Doctor. A Bill refers to the Appointment. These are object references, so the related objects can be reused without copying their complete data.

## 2. Constructor overloading, this and super

```java
class Patient {
    private final String patientId;
    private final String name;
    private final int age;

    Patient(String patientId, String name) {
        this(patientId, name, 18); // this() calls the other constructor
    }

    Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Patient ID is required");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        if (age < 1)
            throw new IllegalArgumentException("Age must be positive");

        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }
}

class SeniorPatient extends Patient {
    SeniorPatient(String id, String name, int age) {
        super(id, name, age); // initialises the parent part first
        if (age < 60)
            throw new IllegalArgumentException("Senior patient must be 60 or older");
    }
}
```

The two Patient constructors are overloaded because they have different parameter lists. `this` refers to the current object and `this(...)` delegates to another constructor in the same class. `super(...)` invokes the parent constructor.

## 3. Preventing invalid objects
Fields are private and are assigned only after validation. Patient IDs and names cannot be blank, age must be positive, and fees must not be negative. Immutable identity fields are declared final. This prevents an object from being created in an invalid state.

## 4. Object creation

```java
Patient patient = new Patient("P101", "Anu", 25);
Doctor doctor = new Doctor("D101", "Dr. Kumar", "General Medicine");
Appointment appointment = new Appointment("A101", patient, doctor);
Bill bill = new Bill("B101", appointment, doctor.getBaseFee());
```

## 5. Conclusion
Constructors initialise objects consistently, constructor overloading supports different creation needs, and object references express the relationship between patient, doctor, appointment and bill.
