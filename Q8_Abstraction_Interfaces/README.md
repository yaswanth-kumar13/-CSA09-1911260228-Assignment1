# Q8 – Abstraction and Interfaces

**Java file:** `AbstractionDemo.java`  
**Purpose:** Demonstrates an abstract patient class, Notifiable and Payable interfaces, multiple interface implementation, and default/static interface methods.

## Run (JDK 21)
```powershell
javac AbstractionDemo.java
java AbstractionDemo
```

## Sample input data
See `data/sample-input.txt`. The example uses a fixed patient ID and payment amount.

## Verification checklist
- AbstractPatient cannot be instantiated directly.
- RegularPatient implements the abstract priority operation.
- PatientPortal implements both Notifiable and Payable.
- Default confirmation and static amount validation methods work as described.

Capture your own terminal output after running the program. No execution screenshot is included yet.
