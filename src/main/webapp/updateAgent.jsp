<%--
  Created by IntelliJ IDEA.
  User: Lakshitha
  Date: 5/16/2025
  Time: 11:40 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Agent</title>
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }
        .edit-container {
            max-width: 600px;
            margin: 50px auto;
            padding: 40px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
        }
        .form-title {
            text-align: center;
            margin-bottom: 30px;
            color: #0d6efd;
        }
        .form-group {
            margin-bottom: 25px;
        }
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }
        .update-btn {
            flex: 1;
            padding: 12px;
            font-weight: 600;
        }
        .cancel-btn {
            flex: 1;
            padding: 12px;
            font-weight: 600;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="edit-container">
        <h2 class="form-title">Edit Agent Details</h2>

        <form id="agentEditForm" action="${pageContext.request.contextPath}/editAgent" method="POST">
            <input type="hidden" name="action" value="update">
            <input type="hidden" id="originalAgentID" name="originalAgentID" value="${agent.agentID}">

            <!-- Agent ID Field (readonly) -->
            <div class="form-group">
                <label for="agentID" class="form-label">Agent ID</label>
                <input type="text" class="form-control" id="agentID" name="agentID"
                       value="${agent.agentID}" readonly>
                <div class="form-text">Agent ID cannot be changed</div>
            </div>

            <!-- Name Field -->
            <div class="form-group">
                <label for="name" class="form-label">Full Name</label>
                <input type="text" class="form-control" id="name" name="name"
                       value="${agent.name}" required >
            </div>

            <!-- Location Dropdown -->
            <div class="form-group">
                <label for="location" class="form-label">Location</label>
                <select class="form-select" id="location" name="location" required>
                    <option value="" disabled>Select location</option>
                    <option value="New York" ${agent.location == 'New York' ? 'selected' : ''}>New York</option>
                    <option value="Los Angeles" ${agent.location == 'Los Angeles' ? 'selected' : ''}>Los Angeles</option>
                    <option value="Chicago" ${agent.location == 'Chicago' ? 'selected' : ''}>Chicago</option>
                    <option value="Florida" ${agent.location == 'Florida' ? 'selected' : ''}>Florida</option>
                    <option value="Miami" ${agent.location == 'Miami' ? 'selected' : ''}>Miami</option>
                </select>
            </div>

            <!-- Contact Number Field -->
            <div class="form-group">
                <label for="contactNumber" class="form-label">Contact Number</label>
                <input type="tel" class="form-control" id="contactNumber" name="contactNumber"
                       value="${agent.contactNumber}" required>
            </div>

            <!-- Action Buttons -->
            <div class="button-group">
                <button type="submit" class="btn btn-primary update-btn">Update</button>
                <a href="agents.jsp" class="btn btn-secondary cancel-btn">Cancel</a>
            </div>
        </form>
    </div>
</div>

<!-- Bootstrap JS Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>

<!-- Form Validation Script -->
<script>
    document.getElementById('agentEditForm').addEventListener('submit', function(e) {
        e.preventDefault();

        // Get form values
        const name = document.getElementById('name').value;
        const contactNumber = document.getElementById('contactNumber').value;

        // Simple validation
        if (name.trim() === '') {
            alert('Please enter a valid name');
            return;
        }

        if (contactNumber.trim() === '') {
            alert('Please enter a valid contact number');
            return;
        }

        // Submit the form if validations pass
        this.submit();
    });
</script>
</body>
</html>