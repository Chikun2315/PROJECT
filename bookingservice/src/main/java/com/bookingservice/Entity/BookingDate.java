package com.bookingservice.Entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity // ✅ This is necessary to mark it as a JPA entity
@Table(name = "booking_date") // Optional: maps to table, rename if needed
public class BookingDate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Bookings bookings;

    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Bookings getBookings() {
        return bookings;
    }

    public void setBookings(Bookings bookings) {
        this.bookings = bookings;
    }
}
