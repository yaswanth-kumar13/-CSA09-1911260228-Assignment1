# Q1 – Analyse the Problem and Identify Objects (4 Marks)

## 1. Problem statement
The Community Health-Centre Appointment and Queue Management System manages walk-in and pre-booked patients. It registers patients, allocates appointment slots and tokens, maintains doctor schedules and waiting queues, calculates consultation bills, and produces a daily summary. Emergency cases receive the highest queue priority, followed by senior citizens and then ordinary patients.

## 2. Inputs and outputs
**Inputs:** patient ID, name, age, patient category, emergency flag, doctor selection, appointment date and time, consultation mode, fee policy and payment details.

**Outputs:** registration confirmation, appointment status, token number, queue position, next-patient details, itemised bill, payment status and daily summary.

## 3. Candidate classes and responsibilities

| Class | Main attributes | Main operations | Reason |
|---|---|---|---|
| Patient | patientId, name, age | getDetails(), updateDetails() | Represents a person receiving care |
| Doctor | doctorId, name, speciality, baseFee, schedule | isAvailable(), displayDetails() | Owns doctor information and availability |
| Appointment | appointmentId, patient, doctor, date, time, mode, status | book(), cancel() | Connects a patient to a doctor and time |
| Token | number, issueDate, patientId | displayToken() | Identifies a visit in the daily queue |
| QueueManager | waitingPatients | addPatient(), getNextPatient() | Applies emergency/senior/normal priority |
| Bill | billId, consultationFee, subsidy, total, paid | calculateTotal(), markPaid() | Separates billing and payment responsibilities |
| HealthCentre | patients, doctors, appointments | registerPatient(), bookAppointment(), dailySummary() | Coordinates the system |

## 4. Business rules and assumptions
1. Patient IDs are unique and non-blank.
2. Token numbers are unique per health-centre branch and service date; a new daily sequence begins for each branch.
3. A doctor cannot have two active appointments at the same date and time.
4. Cancelled appointments release their slots.
5. Emergency patients are served before senior citizens; senior citizens are served before ordinary patients.
6. Within the same priority group, patients are served in token issue order (FIFO).
7. Patient age must be a positive integer. Senior status is assigned at age 60 or above.
8. Only registered patients can book appointments.
9. Consultation fees and subsidies cannot be negative; subsidy cannot exceed the base fee.
10. A bill is marked paid only after a valid payment is recorded.
11. Both in-person and teleconsultation appointments use the same booking and queue workflow, with consultation mode stored as appointment data.
12. If no slot is available, the system informs the patient and does not create an appointment.

## 5. Justification and relationships
A Patient can have multiple Appointments over time. Each Appointment refers to one Patient and one Doctor. A Bill is associated with a completed consultation/appointment. QueueManager manages Tokens and orders waiting patients. HealthCentre coordinates these objects rather than duplicating their data. This separation improves maintainability and allows fee rules or patient categories to be extended without rewriting appointment scheduling.

## 6. Conclusion
The proposed classes model the main entities and assign each responsibility to one component. Explicit uniqueness, conflict and priority rules make the system behaviour predictable and testable.
