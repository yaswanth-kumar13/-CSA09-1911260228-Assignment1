# Q3 – Decision and Iteration Logic

**Java file:** `ControlFlowDemo.java`  
**Purpose:** Demonstrates skipping unavailable slots, detecting conflicts, and selecting emergency/senior/ordinary patients by priority and FIFO token order.

## Run (JDK 21)
```powershell
javac ControlFlowDemo.java
java ControlFlowDemo
```

## Sample input data
See `data/sample-input.txt`. Inputs are constructed in the demonstration so the same case can be reproduced.

## Verification checklist
- First slot is unavailable and second slot conflicts; expected allocation is NONE.
- Emergency patient must be selected before senior and ordinary patients.
- Check empty/null collection handling in the methods.
- Pseudocode in `answer.md` describes the date and active-appointment conditions required by the assignment.

Capture your own terminal output after running the program. No execution screenshot is included yet.
