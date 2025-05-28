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
        String agentIdStr = request.getParameter("agentId");
        if (agentIdStr != null && !agentIdStr.trim().isEmpty()) {
            try {
                int agentId = Integer.parseInt(agentIdStr.trim());
                AgentManagement.deleteAgent(agentId);
                response.getWriter().write("{\"success\": true, \"message\": \"Agent deleted successfully\"}");
            } catch (NumberFormatException e) {
                response.getWriter().write("{\"error\": \"Invalid agent ID format\"}");
            } catch (Exception e) {
                response.getWriter().write("{\"error\": \"Failed to delete agent: " + e.getMessage() + "\"}");
            }
        } else {
            response.getWriter().write("{\"error\": \"Agent ID is required\"}");
        }
    }
}
