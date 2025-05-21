package com.example.appointment_management;

import com.example.appointment_management.model.Appointment;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AppointmentManagement {
    private static final String APPOINTMENTS_FILE_PATH = "src/main/resources/data/appointments.txt";
    private static final String USERS_FILE_RESOURCE = "src/main/resources/data/users.txt";
    private static final String AGENTS_FILE_RESOURCE = "src/main/resources/data/agents.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm[:ss]");

    // Initialize the appointments file in a writable directory
    private File getAppointmentsFile() throws IOException {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdirs();
            System.out.println("Created directory: " + dir.getAbsolutePath());
        }

        File appointmentsFile = new File(dir, "appointments.txt");
        if (!appointmentsFile.exists()) {
            // Copy the initial appointments.txt from resources if it exists
            try (InputStream in = getClass().getClassLoader().getResourceAsStream("data/appointments.txt");
                 OutputStream out = new FileOutputStream(appointmentsFile)) {
                if (in != null) {
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                    System.out.println("Copied initial appointments.txt to: " + appointmentsFile.getAbsolutePath());
                } else {
                    appointmentsFile.createNewFile();
                    System.out.println("Created new appointments file: " + appointmentsFile.getAbsolutePath());
                }
            }
        }
        return appointmentsFile;
    }

    // Read all appointments from the file
    public List<Appointment> readAppointments() throws IOException {
        List<Appointment> appointments = new ArrayList<>();
        File appointmentsFile = getAppointmentsFile();

        try (BufferedReader reader = new BufferedReader(new FileReader(appointmentsFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String appointmentId = parts[0];
                    String userId = parts[1];
                    String agentId = parts[2];
                    LocalDate date = LocalDate.parse(parts[3], DATE_FORMATTER);
                    LocalTime time = LocalTime.parse(parts[4], TIME_FORMATTER);
                    appointments.add(new Appointment(appointmentId, userId, agentId, date, time));
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading appointments: " + e.getMessage());
            throw new IOException("Failed to read appointments: " + e.getMessage(), e);
        }
        return appointments;
    }

    // Write all appointments to the file
    private void writeAppointments(List<Appointment> appointments) throws IOException {
        File appointmentsFile = getAppointmentsFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(appointmentsFile))) {
            for (Appointment appointment : appointments) {
                writer.write(appointment.toString());
                writer.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error writing appointments: " + e.getMessage());
            throw new IOException("Failed to write appointments: " + e.getMessage(), e);
        }
    }

    // Generate unique appointment ID
    private String generateAppointmentId() throws IOException {
        List<Appointment> appointments = readAppointments();
        int maxId = 0;
        for (Appointment appointment : appointments) {
            String id = appointment.getAppointmentId().replace("A", "");
            int num = Integer.parseInt(id);
            if (num > maxId) {
                maxId = num;
            }
        }
        String newId = String.format("A%03d", maxId + 1);
        System.out.println("Generated new appointment ID: " + newId);
        return newId;
    }

    // Validate User ID exists
    public boolean isValidUserId(String userId) throws IOException {
        Set<String> users = new HashSet<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(USERS_FILE_RESOURCE);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            if (is == null) {
                throw new IOException("Users file not found in resources: " + USERS_FILE_RESOURCE);
            }
            String line;
            while ((line = reader.readLine()) != null) {
                users.add(line.trim());
            }
        } catch (Exception e) {
            System.out.println("Error reading users file: " + e.getMessage());
            throw new IOException("Failed to read users file: " + e.getMessage(), e);
        }
        boolean isValid = users.contains(userId);
        System.out.println("Validating User ID: " + userId + " - " + (isValid ? "Valid" : "Invalid"));
        return isValid;
    }

    // Validate Agent ID exists
    public boolean isValidAgentId(String agentId) throws IOException {
        Set<String> agents = new HashSet<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(AGENTS_FILE_RESOURCE);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            if (is == null) {
                throw new IOException("Agents file not found in resources: " + AGENTS_FILE_RESOURCE);
            }
            String line;
            while ((line = reader.readLine()) != null) {
                agents.add(line.trim());
            }
        } catch (Exception e) {
            System.out.println("Error reading agents file: " + e.getMessage());
            throw new IOException("Failed to read agents file: " + e.getMessage(), e);
        }
        boolean isValid = agents.contains(agentId);
        System.out.println("Validating Agent ID: " + agentId + " - " + (isValid ? "Valid" : "Invalid"));
        return isValid;
    }

    // Check for duplicate appointment (same agent, date, and time)
    public boolean isDuplicateAppointment(String agentId, LocalDate date, LocalTime time) throws IOException {
        List<Appointment> appointments = readAppointments();
        for (Appointment appointment : appointments) {
            if (appointment.getAgentId().equals(agentId) &&
                    appointment.getDate().equals(date) &&
                    appointment.getTime().equals(time)) {
                System.out.println("Duplicate appointment found: Agent " + agentId + " on " + date + " at " + time);
                return true;
            }
        }
        return false;
    }

    // Validate date is in the future
    public boolean isDateInFuture(LocalDate date) {
        LocalDate today = LocalDate.now(); // Current date: May 22, 2025
        boolean isFuture = date.isAfter(today);
        System.out.println("Validating date " + date + " - " + (isFuture ? "Future" : "Not in future"));
        return isFuture;
    }

    // Create a new appointment
    public String createAppointment(String userId, String agentId, String date, String time) throws IOException {
        try {
            // Parse date and time
            LocalDate localDate = LocalDate.parse(date, DATE_FORMATTER);
            LocalTime localTime = LocalTime.parse(time, TIME_FORMATTER);

            // Validate User ID
            if (!isValidUserId(userId)) {
                return "Invalid User ID: " + userId;
            }

            // Validate Agent ID
            if (!isValidAgentId(agentId)) {
                return "Invalid Agent ID: " + agentId;
            }

            // Validate duplicate appointment
            if (isDuplicateAppointment(agentId, localDate, localTime)) {
                return "Duplicate appointment: An appointment with Agent " + agentId + " on " + localDate + " at " + localTime + " already exists.";
            }

            // Validate date is in the future
            if (!isDateInFuture(localDate)) {
                return "Date must be in the future (after " + LocalDate.now() + ").";
            }

            // Generate unique appointment ID
            String appointmentId = generateAppointmentId();

            // Create new appointment
            Appointment appointment = new Appointment(appointmentId, userId, agentId, localDate, localTime);
            List<Appointment> appointments = readAppointments();
            appointments.add(appointment);
            writeAppointments(appointments);
            return "Appointment created successfully with ID: " + appointmentId;
        } catch (Exception e) {
            System.out.println("Error creating appointment: " + e.getMessage());
            throw new IOException("Failed to create appointment: " + e.getMessage(), e);
        }
    }

    // Update an existing appointment
    public String updateAppointment(String appointmentId, String date, String time) throws IOException {
        try {
            LocalDate localDate = LocalDate.parse(date, DATE_FORMATTER);
            LocalTime localTime = LocalTime.parse(time, TIME_FORMATTER);
            List<Appointment> appointments = readAppointments();
            boolean found = false;

            for (Appointment appointment : appointments) {
                if (appointment.getAppointmentId().equals(appointmentId)) {
                    // Validate duplicate appointment (excluding the current appointment)
                    for (Appointment other : appointments) {
                        if (!other.getAppointmentId().equals(appointmentId) &&
                                other.getAgentId().equals(appointment.getAgentId()) &&
                                other.getDate().equals(localDate) &&
                                other.getTime().equals(localTime)) {
                            return "Duplicate appointment: An appointment with this agent at this date and time already exists.";
                        }
                    }

                    // Validate date is in the future
                    if (!isDateInFuture(localDate)) {
                        return "Date must be in the future.";
                    }

                    appointment.setDate(localDate);
                    appointment.setTime(localTime);
                    found = true;
                    break;
                }
            }

            if (!found) {
                return "Appointment not found.";
            }

            writeAppointments(appointments);
            return "Appointment updated successfully.";
        } catch (Exception e) {
            System.out.println("Error updating appointment: " + e.getMessage());
            throw new IOException("Failed to update appointment: " + e.getMessage(), e);
        }
    }

    // Delete an appointment
    public String deleteAppointment(String appointmentId) throws IOException {
        try {
            List<Appointment> appointments = readAppointments();
            boolean found = false;

            for (int i = 0; i < appointments.size(); i++) {
                if (appointments.get(i).getAppointmentId().equals(appointmentId)) {
                    appointments.remove(i);
                    found = true;
                    break;
                }
            }

            if (!found) {
                return "Appointment not found.";
            }

            writeAppointments(appointments);
            return "Appointment deleted successfully.";
        } catch (Exception e) {
            System.out.println("Error deleting appointment: " + e.getMessage());
            throw new IOException("Failed to delete appointment: " + e.getMessage(), e);
        }
    }

    // Get appointment by ID
    public Appointment getAppointmentById(String appointmentId) throws IOException {
        List<Appointment> appointments = readAppointments();
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId().equals(appointmentId)) {
                return appointment;
            }
        }
        return null;
    }
}