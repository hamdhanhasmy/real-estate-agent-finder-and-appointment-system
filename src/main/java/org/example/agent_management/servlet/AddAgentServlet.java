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

        response.setContentType("application/json");

        try {
            // Get parameters from request
            String agentIdStr = request.getParameter("agentId");
            String fullName = request.getParameter("fullName");
            String location = request.getParameter("location");
            String contactNumber = request.getParameter("contactNumber");

            // Validate required fields
            if (agentIdStr == null || agentIdStr.trim().isEmpty() ||
                    fullName == null || fullName.trim().isEmpty() ||
                    location == null || location.trim().isEmpty() ||
                    contactNumber == null || contactNumber.trim().isEmpty()) {
                response.getWriter().write("{\"error\": \"All fields are required\"}");
                return;
            }

            // Parse agentId to integer
            int agentId;
            try {
                agentId = Integer.parseInt(agentIdStr.trim());
            } catch (NumberFormatException e) {
                response.getWriter().write("{\"error\": \"Agent ID must be a valid number\"}");
                return;
            }

            // Check if agent already exists
            if (AgentManagement.agentExists(agentId)) {
                response.getWriter().write("{\"error\": \"Agent ID already exists\"}");
                return;
            }

            // Create new Agent object
            Agent agent = new Agent(agentId, fullName.trim(), location.trim(), contactNumber.trim());

            // Save agent data
            AgentManagement.saveAgent(agent);

            // Send success response
            response.getWriter().write("{\"success\": true, \"message\": \"Agent added successfully\"}");

        } catch (Exception e) {
            // Log the error
            e.printStackTrace();
            // Send error response
            response.getWriter().write("{\"error\": \"Failed to save agent: " + e.getMessage() + "\"}");
        }
    }
}

