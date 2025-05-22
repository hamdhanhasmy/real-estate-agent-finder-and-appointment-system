package com.example.servlet;

import com.example.model.Appointment;
import java.io.IOException;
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
        String date = request.getParameter("date");
        String time = request.getParameter("time");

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

        // Update appointment
        try {
            Appointment.edit(context, appointmentId, agentId, date, time);
            response.sendRedirect("appointment.jsp?message=Appointment updated successfully");
        } catch (IOException e) {
            response.sendRedirect("appointment.jsp?message=Error updating appointment");
        }
    }
}