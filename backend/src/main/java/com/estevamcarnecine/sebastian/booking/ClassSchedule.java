package com.estevamcarnecine.sebastian.booking;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

// One class slot in the teacher's calendar. Status is AVAILABLE or BOOKED.
// In M1 this class is replaced by TimeSlot and Booking, with enums and UTC timestamps.
@Entity
@Table(name = "class_schedules")
public class ClassSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime classDateTime;

    @Column(nullable = false)
    private String status;

    private String studentName;

    // JPA needs a no-argument constructor to create objects from database rows.
    protected ClassSchedule() {
    }

    public ClassSchedule(LocalDateTime classDateTime, String status) {
        this.classDateTime = classDateTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getClassDateTime() {
        return classDateTime;
    }

    public void setClassDateTime(LocalDateTime classDateTime) {
        this.classDateTime = classDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}