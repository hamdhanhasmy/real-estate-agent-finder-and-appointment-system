package com.example.realestatemanagement;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/property")
public class PropertyServlet extends HttpServlet {
    private PropertyManager manager = new PropertyManager();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                request.getRequestDispatcher("AddProperty.jsp").forward(request, response);
                break;
            case "edit":
                int editId = Integer.parseInt(request.getParameter("id"));
                Property property = manager.getPropertyById(editId);
                request.setAttribute("property", property);
                request.getRequestDispatcher("updateProperty.jsp").forward(request, response);
                break;
            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                manager.deleteProperty(deleteId);
                response.sendRedirect("property");
                break;
            case "search":
                request.getRequestDispatcher("searchProperties.jsp").forward(request, response);
                break;
            default:
                List<Property> properties = manager.getAllProperties();
                request.setAttribute("properties", properties);
                request.getRequestDispatcher("listProperties.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("create".equals(action)) {
            Property property = new Property(
                    manager.getNextId(),
                    request.getParameter("title"),
                    request.getParameter("location"),
                    Double.parseDouble(request.getParameter("price")),
                    request.getParameter("agentName")
            );
            manager.addProperty(property);
        } else if ("update".equals(action)) {
            Property updated = new Property(
                    Integer.parseInt(request.getParameter("id")),
                    request.getParameter("title"),
                    request.getParameter("location"),
                    Double.parseDouble(request.getParameter("price")),
                    request.getParameter("agentName")
            );
            manager.updateProperty(updated);
        } else if ("search".equals(action)) {
            String location = request.getParameter("location");
            double minPrice = Double.parseDouble(request.getParameter("minPrice"));
            double maxPrice = Double.parseDouble(request.getParameter("maxPrice"));

            List<Property> results = manager.search(location, minPrice, maxPrice);
            request.setAttribute("properties", results);
            request.getRequestDispatcher("listProperties.jsp").forward(request, response);
            return;
        }

        response.sendRedirect("property");
    }
}
