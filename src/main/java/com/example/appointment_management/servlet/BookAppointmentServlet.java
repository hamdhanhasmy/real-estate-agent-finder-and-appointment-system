package com.example.appointment_management.servlet;

import com.example.appointment_management.AppointmentManagement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/BookAppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {
    private AppointmentManagement appointmentManagement;

    @Override
    public void init() throws ServletException {
        appointmentManagement = new AppointmentManagement();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String userId = request.getParameter("userid");
            String agentId = request.getParameter("agentid");
            String date = request.getParameter("date");
            String time = request.getParameter("time");

            // Log the input for debugging
            System.out.println("Booking Appointment - UserID: " + userId + ", AgentID: " + agentId + ", Date: " + date + ", Time: " + time);

            String result = appointmentManagement.createAppointment(userId, agentId, date, time);
            request.setAttribute("message", result);
        } catch (Exception e) {
            e.printStackTrace(); // Log the exception to the console
            request.setAttribute("message", "Error booking appointment: " + e.getMessage());
        }
        request.getRequestDispatcher("/appointment.jsp").forward(request, response);
    }
}