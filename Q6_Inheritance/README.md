# Q6 – Inheritance Hierarchy

**Java file:** `InheritanceDemo.java`  
**Purpose:** Demonstrates a Patient parent type and WalkInPatient, AppointmentPatient and EmergencyPatient subclasses, constructor chaining and overridden priority behaviour.

## Run (JDK 21)
```powershell
javac InheritanceDemo.java
java InheritanceDemo
```

## Sample input data
See `data/sample-input.txt`. Sample patient objects are created in the program.

## Verification checklist
- Parent constructor validation runs before each child constructor body.
- Emergency priority is highest, followed by appointment and walk-in in this demonstration.
- Compare the class diagram and composition discussion in `answer.md` with the implementation.

Capture your own terminal output after running the program. No execution screenshot is included yet.
