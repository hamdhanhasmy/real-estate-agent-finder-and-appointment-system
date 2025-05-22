package com.realestate.servlet;

import com.realestate.model.admin;
import com.realestate.service.adminService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin")
public class adminServlet extends HttpServlet {
    private adminService adminService;

    @Override
    public void init() throws ServletException {
        adminService = new adminService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }

        try {
            List<admin> admins = adminService.getAllAdmins();
            request.setAttribute("admins", admins);
            request.getRequestDispatcher("/WEB-INF/views/admin/list.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Failed to load admin list");
            request.getRequestDispatcher("/WEB-INF/views/admin/list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }

        try {
            switch (action) {
                case "delete":
                    handleDelete(request, response);
                    break;
                case "update":
                    handleUpdate(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/admin");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Operation failed: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String adminId = request.getParameter("adminId");
        if (adminId != null && !adminId.isEmpty()) {
            adminService.deleteAdminById(adminId);
        }
        response.sendRedirect(request.getContextPath() + "/admin");
    }

    private void handleUpdate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String adminId = request.getParameter("adminId");
        if (adminId != null && !adminId.isEmpty()) {
            // Add update logic here if needed
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            response.sendRedirect(request.getContextPath() + "/admin");
        }
    }
}