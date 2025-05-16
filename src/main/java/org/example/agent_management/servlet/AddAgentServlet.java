package org.example.agent_management.servlet;

import org.example.agent_management.model.Agent;
import org.example.agent_management.model.AgentManagement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addAgent")
public class AddAgentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get parameters from request
        String agentId = request.getParameter("agentId");
        String fullName = request.getParameter("fullName");
        String location = request.getParameter("location");
        String contactNumber = request.getParameter("contactNumber");

        /* Validate agentId length (3-8 characters)
        if (agentId == null || agentId.length() < 3 || agentId.length() > 8) {
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Agent ID must be between 3 and 8 characters\"}");
            return;
        } */

        // Check if agent already exists
        if (AgentManagement.agentExists(agentId)) {
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Agent ID already exists\"}");
            return;
        }

        // Create new Agent object
        Agent agent = new Agent(agentId, fullName, location, contactNumber);

        try {
            // Save agent data to file
            AgentManagement.saveAgent(agent);

            // Send success response
            response.setContentType("application/json");
            response.getWriter().write("{\"success\": true, \"message\": \"Agent added successfully\"}");

        } catch (IOException e) {
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Failed to save agent data: " + e.getMessage() + "\"}");
        }
    }
}

