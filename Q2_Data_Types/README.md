# Q2 – Data Types and Data Representation

**Java file:** `DataRepresentation.java`  
**Purpose:** Demonstrates identifiers, age, token number, date/time, money, payment status, doctor arrays and jagged waiting lists.

## Run (JDK 21)
```powershell
javac DataRepresentation.java
java DataRepresentation
```

## Sample input data
See `data/sample-input.txt`. The example values are embedded in the Java demonstration; no keyboard input is required.

## Verification checklist
- Check that money uses `BigDecimal`.
- Check that dates and times use `LocalDate` and `LocalTime`.
- Check that invalid age, blank ID or negative fee is rejected.
- Review the integer overflow note for token numbers in `answer.md`.

Capture your own terminal output after running the program. No execution screenshot is included yet.
