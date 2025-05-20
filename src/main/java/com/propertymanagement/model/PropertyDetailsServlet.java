package com.propertymanagement.model;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

    public class PropertyDetailsServlet extends HttpServlet {
        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            String id = request.getParameter("id");
            Property property = PropertyDataStore.getPropertyById(id);
            request.setAttribute("property", property);
            RequestDispatcher dispatcher = request.getRequestDispatcher("property-details.jsp");
            dispatcher.forward(request, response);
        }
    }

