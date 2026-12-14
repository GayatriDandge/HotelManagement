
package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class bookings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bookin_id;

    private OffsetDateTime booking_date;
    private LocalDate check_in_date;
    private LocalDate check_out_date;
    private int number_of_guests;
    private String bookig_status;
    private BigDecimal total_estimated_amount;
    private OffsetDateTime created;

    @ManyToOne(optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private rooms room;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customers customer;

    public long getBookin_id() {
        return bookin_id;
    }

    public void setBookin_id(long bookin_id) {
        this.bookin_id = bookin_id;
    }

    public OffsetDateTime getBooking_date() {
        return booking_date;
    }

    public void setBooking_date(OffsetDateTime booking_date) {
        this.booking_date = booking_date;
    }

    public LocalDate getCheck_in_date() {
        return check_in_date;
    }

    public void setCheck_in_date(LocalDate check_in_date) {
        this.check_in_date = check_in_date;
    }

    public LocalDate getCheck_out_date() {
        return check_out_date;
    }

    public void setCheck_out_date(LocalDate check_out_date) {
        this.check_out_date = check_out_date;
    }

    public int getNumber_of_guests() {
        return number_of_guests;
    }

    public void setNumber_of_guests(int number_of_guests) {
        this.number_of_guests = number_of_guests;
    }

    public String getBookig_status() {
        return bookig_status;
    }

    public void setBookig_status(String bookig_status) {
        this.bookig_status = bookig_status;
    }

    public BigDecimal getTotal_estimated_amount() {
        return total_estimated_amount;
    }

    public void setTotal_estimated_amount(BigDecimal total_estimated_amount) {
        this.total_estimated_amount = total_estimated_amount;
    }

    public OffsetDateTime getCreated() {
        return created;
    }

    public void setCreated(OffsetDateTime created) {
        this.created = created;
    }

    public rooms getRoom() {
        return room;
    }

    public void setRoom(rooms room) {
        this.room = room;
    }

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }
}
