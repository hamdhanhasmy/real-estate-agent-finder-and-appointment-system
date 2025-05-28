package org.example.agent_management.servlet;

import org.example.agent_management.model.Agent;
import org.example.agent_management.model.AgentManagement;
//import org.example.oop_test.model.ReviewManagement;
//import org.example.oop_test.util.SelectionSort;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.agent_management.util.SelectionSort;

import java.io.IOException;
import java.util.List;

@WebServlet("/agentList")
public class AgentListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchIdStr = request.getParameter("searchId");
        String sortBy = request.getParameter("sortBy");

        List<Agent> agents;

        // Handle search
        if (searchIdStr != null && !searchIdStr.trim().isEmpty()) {
            try {
                int searchId = Integer.parseInt(searchIdStr.trim());
                Agent agent = AgentManagement.loadAgent(searchId);
                agents = agent != null ? List.of(agent) : List.of();
            } catch (NumberFormatException e) {
                agents = List.of();
                request.setAttribute("error", "Invalid search ID format");
            }
        } else {
            agents = AgentManagement.getAllAgents();
            if ("rating".equals(sortBy)) {
                SelectionSort.sortAgentsByRating(agents);
            }
        }

        // Add ratings to request
        for (Agent agent : agents) {
            double rating = ReviewManagement.calculateAgentRating(agent.getAgentId());
            request.setAttribute("rating_" + agent.getAgentId(), String.format("%.1f", rating));
        }

        request.setAttribute("agents", agents);
        request.setAttribute("sortBy", sortBy);
        request.getRequestDispatcher("/agentList.jsp").forward(request, response);
    }
}
