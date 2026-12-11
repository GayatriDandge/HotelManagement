package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tax_details {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long tax_id;
	private long invoice_id;
	private long item_id;
	private String tax_type;
	private int tax_rate;
	private int taxable_amount;
	private int tax_amount;
	
	public long getTax_id() {
		return tax_id;
	}
	public void setTax_id(long tax_id) {
		this.tax_id = tax_id;
	}
	public long getInvoice_id() {
		return invoice_id;
	}
	public void setInvoice_id(long invoice_id) {
		this.invoice_id = invoice_id;
	}
	public long getItem_id() {
		return item_id;
	}
	public void setItem_id(long item_id) {
		this.item_id = item_id;
	}
	public String getTax_type() {
		return tax_type;
	}
	public void setTax_type(String tax_type) {
		this.tax_type = tax_type;
	}
	public int getTax_rate() {
		return tax_rate;
	}
	public void setTax_rate(int tax_rate) {
		this.tax_rate = tax_rate;
	}
	public int getTaxable_amount() {
		return taxable_amount;
	}
	public void setTaxable_amount(int taxable_amount) {
		this.taxable_amount = taxable_amount;
	}
	public int getTax_amount() {
		return tax_amount;
	}
	public void setTax_amount(int tax_amount) {
		this.tax_amount = tax_amount;
	}
	
	
	
}
