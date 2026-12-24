# Q7 – Overriding and Polymorphism

**Java file:** `PolymorphismDemo.java`  
**Purpose:** Demonstrates overloaded register methods, overridden priority calculation, runtime dispatch through a parent-type array, and equals()/hashCode().

## Run (JDK 21)
```powershell
javac PolymorphismDemo.java
java PolymorphismDemo
```

## Sample input data
See `data/sample-input.txt`. Sample objects are created in the program.

## Verification checklist
- Parent-type array calls the implementation belonging to each runtime object.
- Overloaded register methods accept different parameter lists.
- Two QueuePatient objects with the same ID compare equal and have matching hash codes.
- Review @Override and final explanations in `answer.md`.

Capture your own terminal output after running the program. No execution screenshot is included yet.
