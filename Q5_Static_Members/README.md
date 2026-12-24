# Q5 – Static Members and Object Life Cycle

**Java file:** `StaticLifecycleDemo.java`  
**Purpose:** Demonstrates a class-level token sequence, registered-patient count, object references and garbage-collection eligibility.

## Run (JDK 21)
```powershell
javac StaticLifecycleDemo.java
java StaticLifecycleDemo
```

## Sample input data
See `data/sample-input.txt`. This demonstration uses object creation rather than keyboard input.

## Verification checklist
- Consecutive token calls produce consecutive values in one JVM.
- Creating two Patient objects increments the static count to two.
- Setting one reference to null makes that object eligible for collection if no other reference exists (collection timing is not guaranteed).
- Explain why a static counter is not shared across branches or separate JVMs.

Capture your own terminal output after running the program. No execution screenshot is included yet.
