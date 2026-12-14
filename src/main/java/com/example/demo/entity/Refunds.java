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
public class Refunds {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int refund_id;
	@Column(name = "payment_id", insertable = false, updatable = false)
	private int payment_id;
	private String refund_reference;
	private int refund_amount;
	private String refund_reason;
	private String refund_status;
	private String gateway_refund_id;
	private Timestamp refund_date;
	private Timestamp created_at;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false) 
	@JoinColumn(name = "payment_id", nullable = false) 
	private Payments payments;
	public int getRefund_id() {
		return refund_id;
	}
	public void setRefund_id(int refund_id) {
		this.refund_id = refund_id;
	}
	public int getPayment_id() {
		return payment_id;
	}
	public void setPayment_id(int payment_id) {
		this.payment_id = payment_id;
	}
	public String getRefund_reference() {
		return refund_reference;
	}
	public void setRefund_reference(String refund_reference) {
		this.refund_reference = refund_reference;
	}
	public int getRefund_amount() {
		return refund_amount;
	}
	public void setRefund_amount(int refund_amount) {
		this.refund_amount = refund_amount;
	}
	public String getRefund_reason() {
		return refund_reason;
	}
	public void setRefund_reason(String refund_reason) {
		this.refund_reason = refund_reason;
	}
	public String getRefund_status() {
		return refund_status;
	}
	public void setRefund_status(String refund_status) {
		this.refund_status = refund_status;
	}
	public String getGateway_refund_id() {
		return gateway_refund_id;
	}
	public void setGateway_refund_id(String gateway_refund_id) {
		this.gateway_refund_id = gateway_refund_id;
	}
	public Timestamp getRefund_date() {
		return refund_date;
	}
	public void setRefund_date(Timestamp refund_date) {
		this.refund_date = refund_date;
	}
	public Timestamp getCreated_at() {
		return created_at;
	}
	public void setCreated_at(Timestamp created_at) {
		this.created_at = created_at;
	}
	
	
	
	
}
