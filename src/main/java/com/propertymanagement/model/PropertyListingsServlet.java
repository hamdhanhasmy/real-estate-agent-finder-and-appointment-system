package com.propertymanagement.model;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class PropertyListingsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Property> properties = PropertyDataStore.getAllProperties();
        request.setAttribute("properties", properties);
        RequestDispatcher dispatcher = request.getRequestDispatcher("property-listings.jsp");
        dispatcher.forward(request, response);
    }
}

