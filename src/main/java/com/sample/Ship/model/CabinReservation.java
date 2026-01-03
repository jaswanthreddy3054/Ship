package com.sample.Ship.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cabin_reservation")
public class CabinReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservationId")
    private int reservationId;

    @Column(name = "customerId", nullable = false)
    private int customerId;

    @Column(name = "cruiseId", nullable = false)
    private int cruiseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "cabinType", nullable = false)
    private CabinType cabinType;

    @Column(name = "bookingDate", nullable = false)
    private LocalDate bookingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CabinStatus status;

    // ---------- Getters & Setters ----------

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getCruiseId() {
        return cruiseId;
    }

    public void setCruiseId(int cruiseId) {
        this.cruiseId = cruiseId;
    }

    public CabinType getCabinType() {
        return cabinType;
    }

    public void setCabinType(CabinType cabinType) {
        this.cabinType = cabinType;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public CabinStatus getStatus() {
        return status;
    }

    public void setStatus(CabinStatus status) {
        this.status = status;
    }

    // ---------- ENUMS INSIDE SAME FILE ----------

    public enum CabinType {
        STANDARD,
        DELUXE,
        SUITE
    }

    public enum CabinStatus {
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }
}
