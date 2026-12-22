# Q3 – Develop the Decision and Iteration Logic (4 Marks)

## A. Allocate the next available appointment slot

**Inputs:** selected doctor, requested date, requested mode, list of available slots and existing active appointments.  
**Output:** allocated appointment slot or a no-slot message.

```text
ALGORITHM AllocateNextAvailableSlot
    INPUT doctor, requestedDate, requestedMode, slots, appointments
    SET allocatedSlot TO NULL

    IF doctor IS NULL OR requestedDate IS NULL THEN
        DISPLAY "Invalid doctor or date"
        RETURN NULL
    END IF

    FOR EACH slot IN slots
        IF slot IS NOT FOR requestedDate THEN
            CONTINUE
        END IF

        IF slot IS NOT AVAILABLE THEN
            CONTINUE
        END IF

        SET conflict TO FALSE

        FOR EACH appointment IN appointments
            IF appointment IS ACTIVE
               AND appointment.doctorId EQUALS doctor.id
               AND appointment.date EQUALS requestedDate
               AND appointment.time EQUALS slot.time THEN
                SET conflict TO TRUE
                BREAK
            END IF
        END FOR

        IF conflict EQUALS FALSE THEN
            SET allocatedSlot TO slot
            BREAK
        END IF
    END FOR

    IF allocatedSlot IS NULL THEN
        DISPLAY "No appointment slot available"
        RETURN NULL
    ELSE
        MARK allocatedSlot AS BOOKED
        CREATE appointment using doctor, requestedDate,
            allocatedSlot and requestedMode
        DISPLAY "Appointment allocated"
        RETURN allocatedSlot
    END IF
END ALGORITHM
```

## B. Select the next patient from the waiting queue

Priority order: emergency, senior citizen, ordinary patient. Within a priority group, earlier token time is served first.

```text
ALGORITHM SelectNextPatient
    INPUT waitingQueue

    IF waitingQueue IS EMPTY THEN
        DISPLAY "No patients waiting"
        RETURN NULL
    END IF

    SET selectedPatient TO FIRST patient IN waitingQueue

    FOR EACH patient IN waitingQueue
        IF patient IS EMERGENCY THEN
            IF selectedPatient IS NOT EMERGENCY
               OR patient.tokenTime IS EARLIER THAN selectedPatient.tokenTime THEN
                SET selectedPatient TO patient
            END IF
        ELSE IF patient IS SENIOR CITIZEN
            AND selectedPatient IS NOT EMERGENCY THEN
            IF selectedPatient IS NOT SENIOR CITIZEN
               OR patient.tokenTime IS EARLIER THAN selectedPatient.tokenTime THEN
                SET selectedPatient TO patient
            END IF
        ELSE IF patient IS ORDINARY
            AND selectedPatient IS ORDINARY THEN
            IF patient.tokenTime IS EARLIER THAN selectedPatient.tokenTime THEN
                SET selectedPatient TO patient
            END IF
        END IF
    END FOR

    REMOVE selectedPatient FROM waitingQueue
    DISPLAY selectedPatient details
    RETURN selectedPatient
END ALGORITHM
```

## C. Decision and loop constructs
- **if–else:** validates inputs, checks slot conflicts and selects the correct priority category.
- **switch:** can handle appointment status or consultation mode (in-person/teleconsultation) when there are several fixed choices.
- **for/while:** repeats over slots and queue entries; each loop has a finite collection or a condition that changes.
- **break:** stops searching once a conflict is found or a suitable slot is allocated.
- **continue:** skips a slot that is for another date or is unavailable.
- **return:** exits the algorithm and sends back the allocated slot/patient, or NULL when no result exists.

## D. Boundary conditions
The algorithm handles an empty queue, no available slots, invalid doctor/date, all slots already booked and cancelled appointments. Only active appointments create conflicts. A production system should also define a policy for simultaneous booking requests, such as a database transaction or lock, to prevent two users receiving the same slot.

## E. Conclusion
The algorithms use decisions and bounded iteration to allocate a valid slot and select patients in priority order. Explicit empty and unavailable cases prevent invalid allocations.
