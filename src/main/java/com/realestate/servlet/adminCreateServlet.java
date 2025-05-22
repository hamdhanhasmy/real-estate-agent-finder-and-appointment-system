package com.realestate.servlet;

import com.realestate.model.admin;
import com.realestate.service.adminService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/create")
public class adminCreateServlet extends HttpServlet {
    private adminService adminService;

    @Override
    public void init() throws ServletException {
        adminService = new adminService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/admin/create.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String adminId = request.getParameter("adminId");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String fullName = request.getParameter("fullName");
        String role = request.getParameter("role");

        try {
            admin admin = new admin();
            admin.setAdminId(adminId);
            admin.setUsername(username);
            admin.setPassword(password);
            admin.setEmail(email);
            admin.setFullName(fullName);
            admin.setRole(role);
            admin.setActive(true);

            adminService.createAdmin(admin);
            response.sendRedirect(request.getContextPath() + "/admin");
        } catch (Exception e) {
            request.setAttribute("error", "Failed to create admin: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/admin/create.jsp").forward(request, response);
        }
    }
}