package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoice_items")
public class Invoice_items {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long item_id;

    private long invoice_id;
    private String item_name;
    private String item_type;
    private int quantity;
    private int unit_price;
    private int total_price;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoices invoice;

    public Invoices getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoices invoice) {
        this.invoice = invoice;
    }

    // Generate getters and setters for remaining fields using STS:
    // Right-click → Source → Generate Getters and Setters
}