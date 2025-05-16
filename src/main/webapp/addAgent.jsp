<%--
  Created by IntelliJ IDEA.
  User: Lakshitha
  Date: 5/16/2025
  Time: 11:33 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Agent</title>
    <!-- Fixed the CSS link (removed "add agent" rel attribute) -->
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }
        .registration-container {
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
        .submit-btn {
            width: 100%;
            padding: 12px;
            font-weight: 600;
            margin-top: 20px;
        }
        .form-group {
            margin-bottom: 25px;
        }
        .form-label {
            display: block;
            margin-bottom: 8px;
            font-weight: 500;
        }
        .form-text {
            font-size: 0.875em;
            color: #6c757d;
            margin-top: 4px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="registration-container">
        <h2 class="form-title">Add A New Agent</h2>
        <form id="agentRegistrationForm" action="${pageContext.request.contextPath}/addAgent" method="POST">

            <!-- Agent ID Field -->
            <div class="form-group">
                <label for="agentId" class="form-label">Agent ID</label>
                <input type="text" class="form-control" id="agentId" name="agentId" required placeholder="Enter your agent ID">
                <div class="form-text">AgentID must be between 3 & 8 characters</div>
            </div>

            <!-- Name Field -->
            <div class="form-group">
                <label for="fullName" class="form-label">Full Name</label>
                <input type="text" class="form-control" id="fullName" name="fullName" required placeholder="Enter your full name">
            </div>

            <!-- Location Dropdown -->
            <div class="form-group">
                <label for="location" class="form-label">Location</label>
                <select class="form-select" id="location" name="location" required>
                    <option value="" selected disabled>Select your real state location</option>
                    <option value="New York">New York</option>
                    <option value="Los Angeles">Los Angeles</option>
                    <option value="Chicago">Chicago</option>
                    <option value="Florida">Florida</option>
                    <option value="Miami">Miami</option>
                </select>
            </div>

            <!-- Contact Number Field -->
            <div class="form-group">
                <label for="contactNumber" class="form-label">Contact Number</label>
                <input type="tel" class="form-control" id="contactNumber" name="contactNumber" required placeholder="Enter your phone number">
            </div>

            <!-- Submit Button -->
            <div class="form-group">
                <button type="submit" class="btn btn-primary submit-btn">Add Agent</button>
            </div>
        </form>
    </div>
</div>

<!-- Bootstrap JS Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>

<script>
    document.getElementById('agentRegistrationForm').addEventListener('submit', function(e) {
        e.preventDefault();

        // Get form values
        const agentID = document.getElementById('agentId').value;
        const name = document.getElementById('fullName').value;
        const location = document.getElementById('location').value;
        const contactNumber = document.getElementById('contactNumber').value;

        // Simple validation agentID
        if (agentID.length < 3 || agentID.length > 8) {
            alert('AgentID must be between 3 to 8 characters.');
            return;
        }

        // Here you would typically send the data to a server
        console.log({
            agentID,
            name,
            location,
            contactNumber
        });

        alert('Registration successful! (This is a frontend demo)');
        this.submit();
    });
</script>
</body>
</html>
