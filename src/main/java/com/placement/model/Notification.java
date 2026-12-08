package com.placement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String rollNo;
    @Column(length = 1000)
    private String message;
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Notification() { }
    public Notification(String rollNo, String message) {
        this.rollNo = rollNo;
        this.message = message;
    }
    public Long getId() { return id; }
    public String getRollNo() { return rollNo; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
