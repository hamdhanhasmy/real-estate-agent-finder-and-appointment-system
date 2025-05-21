package com.example.appointment_management.servlet;

import com.example.appointment_management.AppointmentManagement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/DeleteAppointmentServlet")
public class DeleteAppointmentServlet extends HttpServlet {
    private AppointmentManagement appointmentManagement;

    @Override
    public void init() throws ServletException {
        appointmentManagement = new AppointmentManagement();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String appointmentId = request.getParameter("appointmentId");
        String result = appointmentManagement.deleteAppointment(appointmentId);
        request.setAttribute("message", result);
        request.getRequestDispatcher("/appointment.jsp").forward(request, response);
    }
}