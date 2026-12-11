package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class rooms {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long room_id;
	private String room_number;
	private String room_type;
	private BigDecimal price_per_night;
	private String room_status;
	private String description;
	private OffsetDateTime created_at;
	
	@OneToMany(mappedBy = "room") 
	private List<bookings> bookings = new ArrayList<>();
	
	public long getRoom_id() {
		return room_id;
	}
	public void setRoom_id(long room_id) {
		this.room_id = room_id;
	}
	public String getRoom_number() {
		return room_number;
	}
	public void setRoom_number(String room_number) {
		this.room_number = room_number;
	}
	public String getRoom_type() {
		return room_type;
	}
	public void setRoom_type(String room_type) {
		this.room_type = room_type;
	}
	public BigDecimal getPrice_per_night() {
		return price_per_night;
	}
	public void setPrice_per_night(BigDecimal price_per_night) {
		this.price_per_night = price_per_night;
	}
	public String getRoom_status() {
		return room_status;
	}
	public void setRoom_status(String room_status) {
		this.room_status = room_status;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public OffsetDateTime getCreated_at() {
		return created_at;
	}
	public void setCreated_at(OffsetDateTime created_at) {
		this.created_at = created_at;
	}
	
	
	
}
