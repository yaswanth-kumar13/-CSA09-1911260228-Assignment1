# Q5 – Apply Static Members and Object Life Cycle (4 Marks)

## 1. Suitable static members
A static member belongs to the class and is shared by all objects of that class.

```java
class TokenGenerator {
    private static int nextToken = 1;

    public static int generateToken() {
        return nextToken++;
    }
}
```

The token sequence is shared by TokenGenerator instances in one running application. A static patient counter can similarly record the number of registered patients:

```java
class PatientRegistry {
    private static int registeredCount = 0;

    public PatientRegistry() {
        registeredCount++;
    }

    public static int getRegisteredCount() {
        return registeredCount;
    }
}
```

## 2. Limitations with multiple branches
A single static counter is shared only within one Java Virtual Machine. It does not coordinate multiple application servers or branches. Two branches may independently generate the same token, and restarting the application resets an in-memory counter. A real multi-branch system should store a branch ID, service date and token sequence in a shared database, with a unique constraint and transaction-safe allocation.

## 3. Object references and life cycle
An object is created with `new`. A reference variable stores a reference to the object, not the object itself. Multiple variables may refer to the same object. When no reachable reference points to an object, it becomes eligible for garbage collection. The Java garbage collector may reclaim its memory; the exact time is not guaranteed. Static references can keep objects reachable for the lifetime of the class loader.

## 4. Conclusion
Static fields are useful for class-wide counters and simple single-process sequences. They are not sufficient for globally unique tokens across branches; persistent, transaction-safe storage is needed for that requirement.
