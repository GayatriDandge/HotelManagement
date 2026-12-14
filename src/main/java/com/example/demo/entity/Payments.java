
package com.example.demo.entity;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int payment_id;

    @Column(name = "booking_id", insertable = false, updatable = false)
    private int booking_id;

    private String payment_reference;
    private int amount;
    private String payment_method;
    private String payment_type;
    private String transaction_id;
    private String idempotency_key;
    private String payment_status;
    private Timestamp payment_date;
    private Timestamp created_at;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private bookings booking;

    @OneToMany(mappedBy = "payments", fetch = FetchType.LAZY)
    private List<Refunds> refunds = new ArrayList<>();

    @OneToMany(mappedBy = "payments", fetch = FetchType.LAZY)
    private List<Payment_audit_logs> auditLogs = new ArrayList<>();

    @OneToMany(mappedBy = "payments", fetch = FetchType.LAZY)
    private List<Payment_allocations> allocations = new ArrayList<>();

    // Getters and Setters

    public int getPayment_id() {
        return payment_id;
    }

    public void setPayment_id(int payment_id) {
        this.payment_id = payment_id;
    }

    public int getBooking_id() {
        return booking_id;
    }

    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }

    public bookings getBooking() {
        return booking;
    }

    public void setBooking(bookings booking) {
        this.booking = booking;
    }

    public String getPayment_reference() {
        return payment_reference;
    }

    public void setPayment_reference(String payment_reference) {
        this.payment_reference = payment_reference;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getIdempotency_key() {
        return idempotency_key;
    }

    public void setIdempotency_key(String idempotency_key) {
        this.idempotency_key = idempotency_key;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public Timestamp getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(Timestamp payment_date) {
        this.payment_date = payment_date;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public List<Refunds> getRefunds() {
        return refunds;
    }

    public void setRefunds(List<Refunds> refunds) {
        this.refunds = refunds;
    }

    public List<Payment_audit_logs> getAuditLogs() {
        return auditLogs;
    }

    public void setAuditLogs(List<Payment_audit_logs> auditLogs) {
        this.auditLogs = auditLogs;
    }

    public List<Payment_allocations> getAllocations() {
        return allocations;
    }

    public void setAllocations(List<Payment_allocations> allocations) {
        this.allocations = allocations;
    }
}
