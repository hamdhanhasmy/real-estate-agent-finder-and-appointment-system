package com.example.servlet;

import com.example.model.Appointment;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletContext;

@WebServlet("/deleteAppointment")
public class DeleteAppointmentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get ServletContext
        ServletContext context = getServletContext();

        // Get appointment ID from request parameter
        String appointmentId = request.getParameter("appointmentId");

        // Validate input
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            response.sendRedirect("appointment.jsp?message=Appointment ID is required");
            return;
        }

        // Delete appointment
        try {
            Appointment.delete(context, appointmentId);
            response.sendRedirect("appointment.jsp?message=Appointment deleted successfully");
        } catch (IOException e) {
            response.sendRedirect("appointment.jsp?message=Error deleting appointment");
        }
    }
}