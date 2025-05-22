package com.realestate.servlet;

import com.realestate.model.admin;
import com.realestate.service.adminService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/edit/*")
public class adminEditServlet extends HttpServlet {
    private adminService adminService;

    @Override
    public void init() throws ServletException {
        adminService = new adminService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo(); // /{adminId}
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }
        String adminId = pathInfo.substring(1);
        admin admin = adminService.getAdminById(adminId);
        if (admin == null) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }
        request.setAttribute("admin", admin);
        request.getRequestDispatcher("/WEB-INF/views/admin/edit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo(); // /{adminId}
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }
        String adminId = pathInfo.substring(1);
        admin existingAdmin = adminService.getAdminById(adminId);
        if (existingAdmin == null) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String fullName = request.getParameter("fullName");
        String role = request.getParameter("role");
        boolean isActive = request.getParameter("isActive") != null;

        existingAdmin.setUsername(username);
        if (password != null && !password.isEmpty()) {
            existingAdmin.setPassword(password);
        }
        existingAdmin.setEmail(email);
        existingAdmin.setFullName(fullName);
        existingAdmin.setRole(role);
        existingAdmin.setActive(isActive);

        try {
            adminService.updateAdmin(existingAdmin);
            response.sendRedirect(request.getContextPath() + "/admin");
        } catch (Exception e) {
            request.setAttribute("error", "Failed to update admin: " + e.getMessage());
            request.setAttribute("admin", existingAdmin);
            request.getRequestDispatcher("/WEB-INF/views/admin/edit.jsp").forward(request, response);
        }
    }
}