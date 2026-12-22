# Q2 – Select Data Types and Represent the Data (4 Marks)

## 1. Java data types

| Data | Type | Reason |
|---|---|---|
| Patient ID | String | IDs may contain letters and leading zeroes |
| Age | int | Whole-number age |
| Appointment date | LocalDate | Type-safe calendar date |
| Appointment time | LocalTime | Type-safe time |
| Token number | int or long | Sequential whole number; long allows a larger sequence |
| Consultation fee | BigDecimal | Exact decimal arithmetic for money |
| Payment status | boolean or enum | boolean for paid/unpaid; enum if multiple states are needed |
| Consultation mode | enum | Restricts values to IN_PERSON or TELECONSULTATION |

## 2. Doctor schedule array
A two-dimensional array can hold a small fixed sample of doctor schedules:

```java
String[][] doctorSchedule = {
    {"D101", "Dr. Arun", "Cardiology", "09:00", "10:00"},
    {"D102", "Dr. Priya", "Neurology", "10:00", "11:00"},
    {"D103", "Dr. Kumar", "General Medicine", "11:00", "12:00"}
};
```

The first row is the column heading conceptually: doctor ID, name, speciality, start time and end time.

## 3. Jagged waiting-list representation
A jagged array allows different doctors to have different queue sizes:

```java
String[][] waitingLists = {
    {"P101", "P102"},
    {"P103"},
    {"P104", "P105", "P106"}
};
```

Each row represents one doctor's waiting list. A real application should use queue/collection objects because the number of patients changes during operation; the array is a simple representation for this question.

## 4. Validation and conversion
- Reject blank patient IDs and names.
- Reject age values less than 1.
- Parse age using `Integer.parseInt()` inside input-validation logic and handle `NumberFormatException`.
- Parse dates and times using `LocalDate.parse()` and `LocalTime.parse()`; reject invalid formats.
- Reject negative fees and use `BigDecimal` constructed from a string, not a double.
- Check doctor availability before saving an appointment.

Example conversion:

```java
String ageText = "25";
int age = Integer.parseInt(ageText);
```

## 5. Precision and overflow risk
A `double` uses binary floating-point representation and can produce small rounding differences in monetary calculations. `BigDecimal` is preferred for fees. An `int` token sequence can overflow above 2,147,483,647; a `long` offers a larger range. The system should also reset or scope token sequences by branch and date.

## 6. Sample records

| Patient ID | Age | Token | Fee | Paid |
|---|---:|---:|---:|---|
| P101 | 25 | 101 | 500.00 | Yes |
| P102 | 65 | 102 | 400.00 | No |
| P103 | 45 | 103 | 600.00 | Yes |

## 7. Conclusion
The selected types represent identifiers, dates, times, money and status appropriately. Arrays demonstrate schedule and queue layouts, while validation prevents invalid records and BigDecimal avoids common monetary precision problems.
