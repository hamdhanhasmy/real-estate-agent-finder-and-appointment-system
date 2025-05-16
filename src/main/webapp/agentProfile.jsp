<%--
  Created by IntelliJ IDEA.
  User: Lakshitha
  Date: 5/16/2025
  Time: 11:39 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Agent Profile</title>
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }
        .profile-container {
            max-width: 600px;
            margin: 50px auto;
            padding: 40px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
        }
        .profile-header {
            text-align: center;
            margin-bottom: 30px;
        }
        .agent-name {
            color: #0d6efd;
            font-size: 1.8rem;
            font-weight: 600;
            margin-bottom: 5px;
        }
        .detail-card {
            padding: 20px;
            margin-bottom: 20px;
            background-color: #f8f9fa;
            border-radius: 8px;
            border-left: 4px solid #0d6efd;
        }
        .detail-row {
            display: flex;
            margin-bottom: 15px;
        }
        .detail-label {
            font-weight: 600;
            width: 120px;
            color: #495057;
        }
        .detail-value {
            flex: 1;
        }
        .rating-stars {
            color: #ffc107;
            font-size: 1.2rem;
        }
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 30px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="profile-container">
        <!-- Agent Header -->
        <div class="profile-header">
            <div class="agent-name">John Doe</div>
            <div class="rating-stars">
                <%
                    int rating = 5;
                    for(int i=1; i<=5; i++) {
                        if(i <= rating) {
                            out.print("<i class='fas fa-star'></i>");
                        } else {
                            out.print("<i class='far fa-star'></i>");
                        }
                    }
                %>
                <span class="badge bg-success ms-2">5/5</span>
            </div>
        </div>

        <!-- Agent Details -->
        <div class="detail-card">
            <div class="detail-row">
                <div class="detail-label">Agent ID:</div>
                <div class="detail-value">AG1001</div>
            </div>
            <div class="detail-row">
                <div class="detail-label">Location:</div>
                <div class="detail-value">New York</div>
            </div>
            <div class="detail-row">
                <div class="detail-label">Contact:</div>
                <div class="detail-value">(212) 555-1234</div>
            </div>
        </div>

        <!-- Action Buttons -->
        <div class="button-group">
            <a href="agents.jsp" class="btn btn-secondary" style="flex: 1;">
                <i class="fas fa-arrow-left"></i> Back to List
            </a>
            <a href="editAgent.jsp?agentID=AG1001" class="btn btn-primary" style="flex: 1;">
                <i class="fas fa-edit"></i> Edit Profile
            </a>
            <button type="button" class="btn btn-danger" style="flex: 1;"
                    data-bs-toggle="modal" data-bs-target="#deleteModal">
                <i class="fas fa-trash-alt"></i> Delete
            </button>
        </div>
    </div>
</div>

<!-- Delete Confirmation Modal -->
<div class="modal fade" id="deleteModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header bg-danger text-white">
                <h5 class="modal-title">Confirm Deletion</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <p>Are you sure you want to delete John Doe's profile?</p>
                <p class="fw-bold">This action cannot be undone.</p>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                <form action="AgentServlet" method="POST" class="mb-0">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="agentID" value="AG1001">
                    <button type="submit" class="btn btn-danger">Delete</button>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
