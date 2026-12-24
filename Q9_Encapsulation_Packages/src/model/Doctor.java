package model;

import java.math.BigDecimal;

public class Doctor {
    private final String id;
    private final String name;
    private final BigDecimal consultationFee;

    public Doctor(String id, String name, BigDecimal consultationFee) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Doctor ID cannot be blank");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Doctor name cannot be blank");
        if (consultationFee == null || consultationFee.signum() < 0)
            throw new IllegalArgumentException("Fee cannot be negative");
        this.id = id.trim();
        this.name = name.trim();
        this.consultationFee = consultationFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getConsultationFee() { return consultationFee; }
}
