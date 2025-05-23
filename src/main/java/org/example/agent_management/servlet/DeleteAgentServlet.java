package org.example.agent_management.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.agent_management.model.AgentManagement;

import java.io.IOException;

@WebServlet("/deleteAgent")
public class DeleteAgentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        String agentId = request.getParameter("agentId");
        if (agentId != null && !agentId.trim().isEmpty()) {
            try {
                AgentManagement.deleteAgent(agentId.trim());
                response.getWriter().write("{\"success\": true, \"message\": \"Agent deleted successfully\"}");
            } catch (Exception e) {
                response.getWriter().write("{\"error\": \"Failed to delete agent: " + e.getMessage() + "\"}");
            }
        } else {
            response.getWriter().write("{\"error\": \"Agent ID is required\"}");
        }
    }
}
