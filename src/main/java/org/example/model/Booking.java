package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private LocalDateTime dateTime;
    private int numberOfPeople;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    public Booking() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDateTime getDateTime() { return dateTime; }
    public int getNumberOfPeople() { return numberOfPeople; }
    public BookingStatus getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
    public void setNumberOfPeople(int numberOfPeople) { this.numberOfPeople = numberOfPeople; }
    public void setStatus(BookingStatus status) { this.status = status; }
}