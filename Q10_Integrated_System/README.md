# Q10 – Integrated Health-Centre Prototype

## Run the program
Requires JDK 17 or later. From this folder:

```powershell
javac -d out src/app/Main.java
java -cp out app.Main
```

The sample run registers three patients, creates in-person and teleconsultation appointments, demonstrates emergency/senior/ordinary queue priority, calculates an eligible patient's subsidised bill and prints a summary.

## Test plan

| ID | Input / condition | Expected result |
|---|---|---|
| T01 | Valid patient details | Patient registered |
| T02 | Duplicate patient ID | Rejected |
| T03 | Age 0 | Rejected |
| T04 | Available doctor slot | Appointment and token created |
| T05 | Same doctor/date/time twice | Second booking rejected |
| T06 | Time not in doctor's schedule | Booking rejected |
| T07 | Emergency, senior and ordinary patients | Emergency, senior, ordinary order |
| T08 | Teleconsultation mode | Mode retained on appointment |
| T09 | Eligible patient | 20% subsidy deducted |
| T10 | Negative fee/subsidy or subsidy greater than fee | Rejected |
| T11 | Empty queue | Message shown; no patient returned |

**Evidence status:** The table contains expected outcomes, not claimed actual results. Run the program locally and record actual results/screenshots before submission.

## Requirement-change evaluation
The original Patient, Doctor, Appointment and Bill classes are retained. Appointment has a consultation mode (IN_PERSON or TELECONSULTATION), so the existing booking process supports both modes. Billing subtracts a separate subsidy from the consultation fee instead of changing the doctor's base fee. In this prototype eligible patients receive a 20% subsidy.

A production system should use a configurable FeePolicy interface and verify eligibility using approved records. The current fixed percentage is a demonstration assumption, not a policy supplied by the assignment.

## Design decision
Retain and extend the original model rather than redesign it. Consultation mode is an appointment attribute, while subsidy is a billing calculation. The changes are local and preserve the original booking and queue responsibilities.

## Limitations
The prototype uses in-memory collections and a console interface. It does not persist data, authenticate users, prevent cross-server booking races, integrate a video platform or send notifications. Token numbers reset when the program restarts. The sample does not replace student-run execution evidence.
