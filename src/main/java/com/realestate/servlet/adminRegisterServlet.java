package com.realestate.servlet;

import com.realestate.model.admin;
import com.realestate.service.adminService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/admin/register")
public class adminRegisterServlet extends HttpServlet {
    private adminService adminService;

    @Override
    public void init() throws ServletException {
        adminService = new adminService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/admin/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String email = request.getParameter("email");
        String fullName = request.getParameter("fullName");
        String role = request.getParameter("role");

        try {
            // Validate passwords match
            if (!password.equals(confirmPassword)) {
                request.setAttribute("error", "Passwords do not match");
                request.getRequestDispatcher("/WEB-INF/views/admin/register.jsp").forward(request, response);
                return;
            }

            // Check if username or email already exists
            if (adminService.isUsernameExists(username)) {
                request.setAttribute("error", "Username already exists");
                request.getRequestDispatcher("/WEB-INF/views/admin/register.jsp").forward(request, response);
                return;
            }

            if (adminService.isEmailExists(email)) {
                request.setAttribute("error", "Email already exists");
                request.getRequestDispatcher("/WEB-INF/views/admin/register.jsp").forward(request, response);
                return;
            }

            // Create new admin with auto-generated ID
            admin admin = new admin();
            admin.setAdminId(UUID.randomUUID().toString().substring(0, 8)); // Generate a short unique ID
            admin.setUsername(username);
            admin.setPassword(password);
            admin.setEmail(email);
            admin.setFullName(fullName);
            admin.setRole(role);
            admin.setActive(true);

            // Save admin
            adminService.createAdmin(admin);

            // Redirect to login page with success message
            response.sendRedirect(request.getContextPath() + "/admin/login?registered=true");
        } catch (Exception e) {
            request.setAttribute("error", "An error occurred during registration. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/admin/register.jsp").forward(request, response);
        }
    }
}