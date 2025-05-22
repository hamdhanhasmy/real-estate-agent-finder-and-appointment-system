package com.example.servlet;

import com.example.model.Appointment;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletContext;

@WebServlet("/newAppointment")
public class NewAppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get ServletContext
        ServletContext context = getServletContext();

        // Get form parameters
        String userId = request.getParameter("userId");
        String agentId = request.getParameter("agentId");
        String date = request.getParameter("date"); // Format: yyyy-MM-dd
        String time = request.getParameter("time"); // Format: HH:mm

        // Validate inputs
        if (userId == null || agentId == null || date == null || time == null ||
                userId.trim().isEmpty() || agentId.trim().isEmpty() || date.trim().isEmpty() || time.trim().isEmpty()) {
            response.sendRedirect("appointment.jsp?message=All fields are required");
            return;
        }

        // Validate User ID and Agent ID
        if (!Appointment.validateUserId(context, userId)) {
            response.sendRedirect("appointment.jsp?message=Invalid User ID");
            return;
        }
        if (!Appointment.validateAgentId(context, agentId)) {
            response.sendRedirect("appointment.jsp?message=Invalid Agent ID");
            return;
        }

        // Validate date and time against current time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Kolkata")); // IST (+0530)
        LocalDateTime appointmentTime = LocalDateTime.parse(date + " " + time, formatter);

        if (appointmentTime.isBefore(currentTime)) {
            response.sendRedirect("appointment.jsp?message=Cannot book appointments before current time (02:10 PM, May 22, 2025 IST)");
            return;
        }

        // Generate next Appointment ID
        String newAppointmentId = Appointment.generateNextAppointmentId(context);

        // Create and save new appointment
        Appointment appointment = new Appointment(newAppointmentId, userId, agentId, date, time);
        try {
            appointment.create(context);
            response.sendRedirect("appointment.jsp?message=Appointment created successfully (ID: " + newAppointmentId + ")");
        } catch (IOException e) {
            response.sendRedirect("appointment.jsp?message=Error creating appointment");
        }
    }
}