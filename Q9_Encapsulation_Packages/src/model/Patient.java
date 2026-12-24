package model;
public class Patient {
    private final String id;
    private String name;
    private int age;
    public Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID cannot be blank");
        setName(name); setAge(age); this.id = id.trim();
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
        this.name = name.trim();
    }
    public void setAge(int age) {
        if (age < 1 || age > 120) throw new IllegalArgumentException("Age must be 1..120");
        this.age = age;
    }
}