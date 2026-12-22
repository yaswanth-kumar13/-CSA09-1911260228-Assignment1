# Q7 – Override Behaviour and Use Polymorphism (4 Marks)

## 1. Overriding and overloading
Overriding occurs when a subclass provides its own implementation of an inherited instance method with the same signature. Overloading means using the same method name with different parameter lists in one class or its inheritance hierarchy.

```java
class Patient {
    public int calculatePriority() { return 1; }
    public void register(String name) { }
    public void register(String name, int age) { } // overloaded
}
class EmergencyPatient extends Patient {
    @Override
    public int calculatePriority() { return 3; }
}
class SeniorPatient extends Patient {
    @Override
    public int calculatePriority() { return 2; }
}
```

## 2. Runtime polymorphism

```java
Patient[] queue = {
    new Patient(),
    new SeniorPatient(),
    new EmergencyPatient()
};

for (Patient patient : queue) {
    System.out.println(patient.calculatePriority());
}
```

The declared type of each array element is Patient, but Java calls the overridden method belonging to the actual object at runtime. For the EmergencyPatient object, the EmergencyPatient implementation is selected. This is dynamic method dispatch.

## 3. Trace
If the third array element refers to an EmergencyPatient, the call `queue[2].calculatePriority()` executes EmergencyPatient.calculatePriority(), returning 3. The reference type controls which methods are available at compile time; the actual object type selects the overridden implementation at runtime.

## 4. Object-method and modifier reasoning
- `@Override` asks the compiler to verify that the method really overrides an inherited method.
- `final` prevents a method from being overridden or a class from being extended when applied to those declarations.
- `equals()` defines logical equality. A class should override it when two distinct objects with the same meaningful identifier should be considered equal.
- Whenever `equals()` is overridden, `hashCode()` must also be overridden so equal objects have equal hash codes. Patient identity can use patientId.

## 5. Conclusion
Overriding supports category-specific priority, overloading supports convenient method signatures, and parent-type references allow one queue to process different patient types consistently.
