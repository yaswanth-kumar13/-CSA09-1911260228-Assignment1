# Programming in Java – Assignment 1 (CO1)

**Student:** Yaswanth Kumar H  
**Register Number:** 1911260228  
**Course:** CSA09 – Programming in Java  
**Assignment:** Object-Oriented System Design and Implementation  
**Scenario:** Community Health-Centre Appointment and Queue Management System  
**Java version:** JDK 21 (verify locally with `java -version` and `javac -version`).

## Repository structure and question-wise result

| Folder | Java source / content | Result demonstrated |
|---|---|---|
| `Q1_Problem_Analysis` | `ProblemAnalysis.java`, analysis report, sample data | Prints inputs, outputs, candidate classes, responsibilities and business rules. |
| `Q2_Data_Types` | `DataRepresentation.java`, sample data | Demonstrates suitable types, arrays, dates/times, BigDecimal and validation. |
| `Q3_Control_Statements` | `ControlFlowDemo.java`, pseudocode, sample data | Demonstrates slot-conflict handling and emergency/senior/ordinary queue priority. |
| `Q4_Classes_Constructors` | `ClassDesignDemo.java`, class design, sample data | Demonstrates Patient, Doctor, Appointment, Bill, constructor overloading, this and super. |
| `Q5_Static_Members` | `StaticLifecycleDemo.java`, sample data | Demonstrates static token/patient counters and object-reference lifetime. |
| `Q6_Inheritance` | `InheritanceDemo.java`, UML and sample data | Demonstrates a patient hierarchy, constructor chaining and specialised priority. |
| `Q7_Polymorphism` | `PolymorphismDemo.java`, sample data | Demonstrates overloading, overriding, runtime dispatch, equals and hashCode. |
| `Q8_Abstraction_Interfaces` | `AbstractionDemo.java`, sample data | Demonstrates an abstract class, two interfaces and default/static interface methods. |
| `Q9_Encapsulation_Packages` | Packaged Java source under `src/model`, `src/service`, `src/app` | Demonstrates private fields, validated constructors, fee checks and appointment-conflict rejection. |
| `Q10_Integrated_System` | `src/app/Main.java`, test plan, sample data | Console prototype for registration, booking, priority queue, billing, teleconsultation and subsidy. |

Each question folder contains its own README, answer/report and sample input data. Java examples are separate from the written explanations. The `data` files document reproducible sample values; most small demonstrations initialise those values in code rather than reading from the keyboard.

## Compile and execute

Open PowerShell in the required question folder. For Q1–Q8, compile and run the named class:

```powershell
javac ProblemAnalysis.java
java ProblemAnalysis
```

Replace `ProblemAnalysis` with the Java filename/class name in that folder:
- Q2: `DataRepresentation`
- Q3: `ControlFlowDemo`
- Q4: `ClassDesignDemo`
- Q5: `StaticLifecycleDemo`
- Q6: `InheritanceDemo`
- Q7: `PolymorphismDemo`
- Q8: `AbstractionDemo`

For Q9, from `Q9_Encapsulation_Packages`:

```powershell
javac -d out src/model/Patient.java src/model/Doctor.java src/model/Appointment.java src/model/Bill.java src/service/AppointmentService.java src/app/Main.java
java -cp out app.Main
```

For Q10, from `Q10_Integrated_System`:

```powershell
javac -d out src/app/Main.java
java -cp out app.Main
```

## Testing and submission evidence

Each question README contains a run command and a verification checklist. Q10 includes a test plan with expected outcomes. The sample data and expected results are not claimed as actual execution evidence. The student must compile and run each program locally, record actual results, and add genuine terminal screenshots/output evidence before final submission. No screenshots have been added, as requested.

## Academic integrity and limitations

This repository is a working assignment draft. The student must review, execute, understand and be able to explain every submitted program. The prototypes use in-memory/sample data; they are not a production booking system and do not provide persistent storage, authentication or multi-server concurrency control. Cite any external material used in the final report.
