<%--
  Created by IntelliJ IDEA.
  User: Lakshitha
  Date: 5/16/2025
  Time: 11:37 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.agent_management.model.Agent" %>
<%@ page import="org.example.agent_management.model.AgentManagement" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Agent List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }
        .main-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        .page-title {
            text-align: center;
            color: #0d6efd;
            font-size: 2rem;
            margin-bottom: 30px;
        }
        .search-container {
            max-width: 600px;
            margin: 0 auto 30px;
            position: relative;
        }
        .search-container .search-button {
            position: absolute;
            right: 0;
            top: 0;
            bottom: 0;
            padding: 0 20px;
            background-color: #0d6efd;
            border: none;
            color: white;
            border-radius: 0 4px 4px 0;
        }
        .agent-card {
            background: white;
            border-radius: 8px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            border-left: 4px solid #0d6efd;
        }
        .agent-name {
            color: #0d6efd;
            font-size: 1.25rem;
            font-weight: 600;
            margin-bottom: 15px;
        }
        .agent-info {
            margin-bottom: 8px;
            color: #495057;
        }
        .agent-info strong {
            color: #212529;
            margin-right: 8px;
        }
        .rating {
            color: #ffd700;
            margin-right: 5px;
        }
        .rating-text {
            color: #6c757d;
        }
        .btn-view {
            background-color: #0d6efd;
            color: white;
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            margin-right: 10px;
            font-size: 0.9rem;
        }
        .btn-properties {
            background-color: #198754;
            color: white;
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            font-size: 0.9rem;
        }
        .btn-view:hover, .btn-properties:hover {
            opacity: 0.9;
            color: white;
        }
        .pagination {
            justify-content: center;
            margin-top: 30px;
        }
        .pagination .page-link {
            color: #0d6efd;
            padding: 8px 16px;
        }
        .pagination .active .page-link {
            background-color: #0d6efd;
            border-color: #0d6efd;
        }
        .add-agent-btn {
            position: fixed;
            bottom: 30px;
            right: 30px;
            background-color: #0d6efd;
            color: white;
            padding: 15px 25px;
            border-radius: 50px;
            text-decoration: none;
            box-shadow: 0 4px 10px rgba(13, 110, 253, 0.3);
            display: flex;
            align-items: center;
            gap: 8px;
        }
        .add-agent-btn:hover {
            background-color: #0b5ed7;
            color: white;
        }
    </style>
</head>
<body>
<div class="main-container">
    <h1 class="page-title">Agent List</h1>

    <!-- Search Bar -->
    <div class="search-container">
        <input type="text" id="searchInput" class="form-control" placeholder="Search agents by ID...">
        <button class="search-button">
            <i class="fas fa-search"></i> Search
        </button>
    </div>

    <!-- Agent Cards Container -->
    <div class="agent-cards">
        <%
            // Get sorted agents from AgentManagement
            List<Agent> agents = AgentManagement.getAllAgentsSortedByRating();

            if (agents != null && !agents.isEmpty()) {
                for (Agent agent : agents) {
                    double rating = AgentManagement.getAgentRating(agent.getAgentId());
                    int fullStars = (int) rating;
        %>
        <div class="agent-card">
            <div class="agent-name"><%= agent.getFullName() %></div>
            <div class="agent-info">
                <strong>Agent ID:</strong> <%= agent.getAgentId() %>
            </div>
            <div class="agent-info">
                <strong>Location:</strong> <%= agent.getLocation() %>
            </div>
            <div class="agent-info">
                <strong>Contact:</strong> <%= agent.getContactNumber() %>
            </div>
            <div class="agent-info">
                <strong>Rating:</strong>
                <span class="rating">
                        <% for(int i = 0; i < fullStars; i++) { %>
                            <i class="fas fa-star"></i>
                        <% } %>
                        <% for(int i = fullStars; i < 5; i++) { %>
                            <i class="far fa-star"></i>
                        <% } %>
                    </span>
                <span class="rating-text"><%= String.format("%.1f", rating) %>/5</span>
            </div>
            <div class="mt-3">
                <a href="agentProfile.jsp?id=<%= agent.getAgentId() %>" class="btn-view">
                    <i class="fas fa-eye"></i> View
                </a>
                <a href="agentProperties?id=<%= agent.getAgentId() %>" class="btn-properties">
                    <i class="fas fa-home"></i> Properties
                </a>
            </div>
        </div>
        <%
            }
        } else {
        %>
        <div class="text-center text-muted mt-5">
            <i class="fas fa-info-circle me-2"></i>No agents found
        </div>
        <%
            }
        %>
    </div>

    <!-- Pagination -->
    <nav aria-label="Page navigation">
        <ul class="pagination">
            <li class="page-item">
                <a class="page-link" href="#" aria-label="Previous">
                    <span aria-hidden="true">Previous</span>
                </a>
            </li>
            <li class="page-item active"><a class="page-link" href="#">1</a></li>
            <li class="page-item"><a class="page-link" href="#">2</a></li>
            <li class="page-item"><a class="page-link" href="#">3</a></li>
            <li class="page-item">
                <a class="page-link" href="#" aria-label="Next">
                    <span aria-hidden="true">Next</span>
                </a>
            </li>
        </ul>
    </nav>

    <!-- Floating Add Agent Button -->
    <a href="addAgent.jsp" class="add-agent-btn">
        <i class="fas fa-plus"></i> Add New Agent
    </a>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Search functionality
    document.getElementById('searchInput').addEventListener('input', function(e) {
        const searchText = e.target.value.toLowerCase();
        const agentCards = document.querySelectorAll('.agent-card');

        agentCards.forEach(card => {
            const text = card.textContent.toLowerCase();
            card.style.display = text.includes(searchText) ? 'block' : 'none';
        });
    });
</script>
</body>
</html>
