package com.example.servlet;

import com.example.model.Appointment;
import java.io.IOException;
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
        String date = request.getParameter("date");
        String time = request.getParameter("time");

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