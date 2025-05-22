package com.example.model;

import com.example.filehandler.AppointmentFileHandler;
import jakarta.servlet.ServletContext;
import java.io.*;
import java.util.*;

public class Appointment {
    private String appointmentId;
    private String userId;
    private String agentId;
    private String date;
    private String time;

    // Constructor
    public Appointment(String appointmentId, String userId, String agentId, String date, String time) {
        this.appointmentId = appointmentId;
        this.userId = userId;
        this.agentId = agentId;
        this.date = date;
        this.time = time;
    }

    // Getters and setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getAgentId() { return agentId; }
    public void setAgentId(String agentId) { this.agentId = agentId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    // Validate User ID by reading users.txt
    public static boolean validateUserId(ServletContext context, String userId) throws IOException {
        List<String> lines = AppointmentFileHandler.readFile(context, "users.txt");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length > 0 && parts[0].trim().equals(userId)) {
                return true;
            }
        }
        return false;
    }

    // Validate Agent ID by reading agent_data.txt
    public static boolean validateAgentId(ServletContext context, String agentId) throws IOException {
        List<String> lines = AppointmentFileHandler.readFile(context, "agent_data.txt");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length > 0) {
                String[] agentDetails = parts[0].split(":");
                if (agentDetails.length > 1 && agentDetails[1].trim().equals(agentId)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Generate the next Appointment ID (e.g., A000, A001)
    public static String generateNextAppointmentId(ServletContext context) throws IOException {
        List<String> lines = AppointmentFileHandler.readFile(context, "appointments.txt");
        int maxId = -1;
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length > 0) {
                String id = parts[0].trim().replace("A", "");
                try {
                    int num = Integer.parseInt(id);
                    if (num > maxId) {
                        maxId = num;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid IDs
                }
            }
        }
        return String.format("A%03d", maxId + 1); // e.g., A000, A001
    }

    // Create a new appointment and save to appointments.txt
    public void create(ServletContext context) throws IOException {
        String appointmentData = String.format("%s,%s,%s,%s,%s",
                appointmentId, userId, agentId, date, time);
        AppointmentFileHandler.appendToFile(context, "appointments.txt", appointmentData);
    }

    // Edit an existing appointment in appointments.txt
    public static void edit(ServletContext context, String appointmentId, String newAgentId, String newDate, String newTime) throws IOException {
        List<String> lines = AppointmentFileHandler.readFile(context, "appointments.txt");
        List<String> updatedLines = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length > 0 && parts[0].trim().equals(appointmentId)) {
                updatedLines.add(String.format("%s,%s,%s,%s,%s",
                        appointmentId, parts[1].trim(), newAgentId, newDate, newTime));
            } else {
                updatedLines.add(line);
            }
        }
        AppointmentFileHandler.writeFile(context, "appointments.txt", updatedLines);
    }

    // Delete an appointment from appointments.txt
    public static void delete(ServletContext context, String appointmentId) throws IOException {
        List<String> lines = AppointmentFileHandler.readFile(context, "appointments.txt");
        List<String> updatedLines = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length > 0 && !parts[0].trim().equals(appointmentId)) {
                updatedLines.add(line);
            }
        }
        AppointmentFileHandler.writeFile(context, "appointments.txt", updatedLines);
    }

    // Get all appointments from appointments.txt
    public static List<Appointment> getAllAppointments(ServletContext context) throws IOException {
        List<Appointment> appointments = new ArrayList<>();
        List<String> lines = AppointmentFileHandler.readFile(context, "appointments.txt");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                appointments.add(new Appointment(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                ));
            }
        }
        return appointments;
    }
}