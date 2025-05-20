package com.propertymanagement.model;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Arrays;

public class AddPropertyServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = "P" + (PropertyDataStore.getAllProperties().size() + 1);
        String title = request.getParameter("title");
        String type = request.getParameter("type");
        String address = request.getParameter("address");
        String price = request.getParameter("price");
        String status = request.getParameter("status");
        String agent = request.getParameter("agent");
        int bedrooms = Integer.parseInt(request.getParameter("bedrooms"));
        int bathrooms = Integer.parseInt(request.getParameter("bathrooms"));
        int sqft = Integer.parseInt(request.getParameter("sqft"));
        String description = request.getParameter("description");
        String[] featuresArr = request.getParameterValues("features");
        java.util.List<String> features = featuresArr != null ? Arrays.asList(featuresArr) : new java.util.ArrayList<>();

        Property property = new Property(id, title, type, address, price, status, agent, bedrooms, bathrooms, sqft, description, features);
        PropertyDataStore.addProperty(property);

        response.sendRedirect("property-listings");
    }
}

