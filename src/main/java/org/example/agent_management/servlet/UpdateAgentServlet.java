package org.example.agent_management.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.agent_management.model.AgentManagement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/updateAgent")
public class UpdateAgentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Agent> allAgents = AgentManagement.getAllAgents();
        List<Integer> agentIdList = new ArrayList<>();
        for (Agent a : allAgents) {
            agentIdList.add(a.getAgentId());
        }
        request.setAttribute("agentIdList", agentIdList);

        String agentIdStr = request.getParameter("agentId");
        if (agentIdStr != null && !agentIdStr.trim().isEmpty()) {
            try {
                int agentId = Integer.parseInt(agentIdStr);
                Agent agent = AgentManagement.loadAgent(agentId);
                if (agent != null) {
                    request.setAttribute("agent", agent);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid agent ID format");
            }
        }
        request.getRequestDispatcher("/updateAgent.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String agentIdStr = request.getParameter("agentId");
        String fullName = request.getParameter("fullName");
        String location = request.getParameter("location");
        String contactNumber = request.getParameter("contactNumber");

        if (agentIdStr != null && !agentIdStr.trim().isEmpty()) {
            try {
                int agentId = Integer.parseInt(agentIdStr);
                AgentManagement.updateAgent(
                        agentId,
                        (fullName != null) ? fullName.trim() : "",
                        (location != null) ? location.trim() : "",
                        (contactNumber != null) ? contactNumber.trim() : ""
                );
                response.sendRedirect("updateAgent?agentId=" + agentId);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid agent ID format");
            }
        }
    }
}