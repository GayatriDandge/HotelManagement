package com.example.demo.entity;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Payment_allocations {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int allocation_id;
	@Column(name = "payment_id", insertable = false, updatable = false)
	private int payment_id;
	@Column(name = "invoice_id", insertable = false, updatable = false)
	private int invoice_id;
	private int allocated_amount;
	private Timestamp allocated_at;
	
	// PaymentAllocation.java 
	@ManyToOne(fetch = FetchType.LAZY, optional = false) 
	@JoinColumn(name = "payment_id", nullable = false) 
	private Payments payments; 
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "invoice_id", nullable = false) 
	private Invoices invoice;
	
	public int getAllocation_id() {
		return allocation_id;
	}
	public void setAllocation_id(int allocation_id) {
		this.allocation_id = allocation_id;
	}
	public int getPayment_id() {
		return payment_id;
	}
	public void setPayment_id(int payment_id) {
		this.payment_id = payment_id;
	}
	public int getInvoice_id() {
		return invoice_id;
	}
	public void setInvoice_id(int invoice_id) {
		this.invoice_id = invoice_id;
	}
	public int getAllocated_amount() {
		return allocated_amount;
	}
	public void setAllocated_amount(int allocated_amount) {
		this.allocated_amount = allocated_amount;
	}
	public Timestamp getAllocated_at() {
		return allocated_at;
	}
	public void setAllocated_at(Timestamp allocated_at) {
		this.allocated_at = allocated_at;
	}
	
	
	
	
}
