# Q9 – Encapsulation, Packages and Validation

**Source layout:** `src/model`, `src/service`, `src/app`  
**Classes:** Patient, Doctor, Appointment and Bill in `model`; AppointmentService in `service`; Main in `app`.

## Compile and run (PowerShell, JDK 21)
```powershell
javac -d out src/model/Patient.java src/model/Doctor.java src/model/Appointment.java src/model/Bill.java src/service/AppointmentService.java src/app/Main.java
java -cp out app.Main
```

## Sample input data
See `data/sample-input.txt`. The application creates a valid patient, doctor, appointment and bill, then tests a duplicate booking, a negative fee and a blank patient ID.

## Verification checklist
- Valid patient, doctor, appointment and bill are accepted.
- Blank IDs/names, invalid ages and negative fees are rejected by constructors.
- Duplicate doctor/date/time booking is rejected.
- Private fields are accessed through public getters and validated operations.
- The source is separated into model, service and app packages.

Capture your own terminal output after running the program. No execution screenshot is included yet.
