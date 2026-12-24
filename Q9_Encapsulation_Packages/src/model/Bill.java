package model;

import java.math.BigDecimal;

public class Bill {
    private final String billId;
    private final Appointment appointment;
    private final BigDecimal fee;
    private final BigDecimal subsidy;
    private boolean paid;

    public Bill(String billId, Appointment appointment, BigDecimal fee, BigDecimal subsidy) {
        if (billId == null || billId.isBlank())
            throw new IllegalArgumentException("Bill ID cannot be blank");
        if (appointment == null)
            throw new IllegalArgumentException("Appointment is required");
        if (fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Fee cannot be negative");
        if (subsidy == null || subsidy.signum() < 0 || subsidy.compareTo(fee) > 0)
            throw new IllegalArgumentException("Invalid subsidy");
        this.billId = billId.trim();
        this.appointment = appointment;
        this.fee = fee;
        this.subsidy = subsidy;
        this.paid = false;
    }

    public BigDecimal calculateTotal() { return fee.subtract(subsidy); }
    public boolean isPaid() { return paid; }
    public void markPaid() { paid = true; }
}
