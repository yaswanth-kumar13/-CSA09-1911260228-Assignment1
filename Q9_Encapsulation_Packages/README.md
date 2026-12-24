# Q9 – Encapsulation, Packages and Validation

**Source layout:** `src/model`, `src/service`, `src/app`  
**Purpose:** Separates domain objects, appointment service logic and the application entry point. Validates patient details, fees and appointment conflicts.

## Compile and run (PowerShell, JDK 21)
```powershell
javac -d out src/model/Patient.java src/model/Appointment.java src/service/AppointmentService.java src/app/Main.java
java -cp out app.Main
```

## Sample input data
See `data/sample-input.txt`. The application constructs a valid appointment and then attempts a conflicting appointment.

## Verification checklist
- Valid patient and appointment are accepted.
- Duplicate doctor/date/time booking is rejected.
- Patient ID, name and age validation reject invalid values.
- Fee validation rejects null or negative amounts.

Capture your own terminal output after running the program. No execution screenshot is included yet.
