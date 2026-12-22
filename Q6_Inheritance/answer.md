# Q6 – Build an Inheritance Hierarchy (4 Marks)

## 1. Proposed hierarchy

```text
                 Patient
                    |
       +------------+-------------+
       |            |             |
  WalkInPatient AppointmentPatient EmergencyPatient
```

All three categories share patient identity, name and age. They specialise the way a visit is scheduled or prioritised.

## 2. UML-style class diagram

```mermaid
classDiagram
    class Patient {
      -String patientId
      -String name
      -int age
      +getPatientId() String
      +calculatePriority() int
    }
    class WalkInPatient {
      +calculatePriority() int
    }
    class AppointmentPatient {
      -String appointmentId
      +calculatePriority() int
    }
    class EmergencyPatient {
      -String emergencyNote
      +calculatePriority() int
    }
    Patient <|-- WalkInPatient
    Patient <|-- AppointmentPatient
    Patient <|-- EmergencyPatient
```

## 3. Inherited and specialised behaviour
Patient contains common fields and validation. WalkInPatient represents a patient without a pre-booked slot. AppointmentPatient stores the appointment reference. EmergencyPatient stores an emergency note and receives the highest queue priority. Each subclass inherits the common patient identity and overrides category-specific behaviour.

## 4. Constructor order and super
When a subclass object is created, the parent constructor runs before the subclass constructor body. The subclass uses `super(id, name, age)` to initialise the common Patient fields. This avoids duplicate validation and field initialisation.

## 5. Inheritance or composition?
Inheritance is suitable when a category is a stable kind of Patient and shares the Patient contract. However, emergency status can change and a senior citizen may also be an emergency case. For a larger system, composition (for example, a Patient with a PriorityPolicy or patient flags) is more flexible than forcing mutually exclusive subclasses. This assignment uses subclasses to demonstrate inheritance, while the integrated prototype can keep priority policy separate.

## 6. Conclusion
The hierarchy reuses common patient data and permits specialised priority behaviour. Composition is preferable when categories overlap or change during a patient's visit.
