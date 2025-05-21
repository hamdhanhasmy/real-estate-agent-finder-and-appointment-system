package com.example.appointment_management.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private String appointmentId;
    private String userId;
    private String agentId;
    private LocalDate date;
    private LocalTime time;

    // Constructor
    public Appointment(String appointmentId, String userId, String agentId, LocalDate date, LocalTime time) {
        this.appointmentId = appointmentId;
        this.userId = userId;
        this.agentId = agentId;
        this.date = date;
        this.time = time;
    }

    // Getters and Setters
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    // toString method for file storage
    @Override
    public String toString() {
        return appointmentId + "," + userId + "," + agentId + "," + date + "," + time;
    }
}