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

@WebServlet("/editAppointment")
public class EditAppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get ServletContext
        ServletContext context = getServletContext();

        // Get form parameters
        String appointmentId = request.getParameter("appointmentId");
        String agentId = request.getParameter("agentId");
        String date = request.getParameter("date"); // Format: yyyy-MM-dd
        String time = request.getParameter("time"); // Format: HH:mm

        // Validate inputs
        if (appointmentId == null || agentId == null || date == null || time == null ||
                appointmentId.trim().isEmpty() || agentId.trim().isEmpty() || date.trim().isEmpty() || time.trim().isEmpty()) {
            response.sendRedirect("appointment.jsp?message=All fields are required");
            return;
        }

        // Validate Agent ID
        if (!Appointment.validateAgentId(context, agentId)) {
            response.sendRedirect("appointment.jsp?message=Invalid Agent ID");
            return;
        }

        // Validate date and time against current time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Kolkata")); // IST (+0530)
        LocalDateTime appointmentTime = LocalDateTime.parse(date + " " + time, formatter);

        if (appointmentTime.isBefore(currentTime)) {
            response.sendRedirect("appointment.jsp?message=Cannot edit appointment to a time before current time (02:16 PM, May 22, 2025 IST)");
            return;
        }

        // Update appointment
        try {
            Appointment.edit(context, appointmentId, agentId, date, time);
            response.sendRedirect("appointment.jsp?message=Appointment updated successfully");
        } catch (IOException e) {
            response.sendRedirect("appointment.jsp?message=Error updating appointment");
        }
    }
}