package org.example.agent_management.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.agent_management.model.Agent;
import org.example.agent_management.model.AgentManagement;

import java.io.IOException;

@WebServlet("/agentProfile")
public class AgentProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String agentId = request.getParameter("id");

        if (agentId == null || agentId.trim().isEmpty()) {
            response.sendRedirect("agentList");
            return;
        }

        Agent agent = AgentManagement.loadAgent(agentId);

        if (agent == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Agent not found");
            return;
        }

        request.setAttribute("agent", agent);
        request.getRequestDispatcher("/agentProfile.jsp").forward(request, response);
    }
}