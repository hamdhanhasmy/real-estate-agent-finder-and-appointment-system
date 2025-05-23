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
        List<String> agentIdList = new ArrayList<>();
        for (Agent a : allAgents) {
            agentIdList.add(a.getAgentId());
        }
        request.setAttribute("agentIdList", agentIdList);

        String agentId = request.getParameter("agentId");
        if (agentId != null && !agentId.trim().isEmpty()) {
            Agent agent = AgentManagement.loadAgent(agentId);
            if (agent != null) {
                request.setAttribute("agent", agent);
            }
        }
        request.getRequestDispatcher("/updateAgent.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String agentId = request.getParameter("agentId");
        String fullName = request.getParameter("fullName");
        String location = request.getParameter("location");
        String contactNumber = request.getParameter("contactNumber");

        if (agentId != null && !agentId.trim().isEmpty()) {
            AgentManagement.updateAgent(
                    agentId.trim(),
                    (fullName != null) ? fullName.trim() : "",
                    (location != null) ? location.trim() : "",
                    (contactNumber != null) ? contactNumber.trim() : ""
            );
        }
        response.sendRedirect("updateAgent?agentId=" + agentId);
    }
}