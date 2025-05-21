<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Real Estate Agent Finder - Edit Appointment</title>
    <style>
        /* Consistent styling with previous files */
        body {
            margin: 0;
            font-family: Arial, sans-serif;
        }
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 15px 20px;
            text-align: center;
        }
        .header h1 {
            margin: 0;
            font-size: 24px;
        }
        .nav-panel {
            background-color: #34495e;
            padding: 10px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .nav-panel a {
            color: white;
            text-decoration: none;
            padding: 10px 15px;
            font-size: 16px;
        }
        .nav-panel a:hover {
            background-color: #1abc9c;
            border-radius: 5px;
        }
        .nav-left {
            display: flex;
            gap: 10px;
        }
        .nav-right {
            display: flex;
            gap: 10px;
        }
        .content {
            padding: 20px;
            text-align: center;
        }
        .form-container {
            max-width: 500px;
            margin: 0 auto;
            padding: 20px;
            background-color: #f5f5f5;
            border-radius: 5px;
        }
        .form-container label {
            display: block;
            text-align: left;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .form-container input {
            width: 100%;
            padding: 8px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .form-container button {
            background-color: #1abc9c;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            margin-right: 10px;
        }
        .form-container button:hover {
            background-color: #16a085;
        }
        .form-container .cancel-button {
            background-color: #7f8c8d;
            color: white;
        }
        .form-container .cancel-button:hover {
            background-color: #6c7a89;
        }
    </style>
</head>
<body>
<!-- Header with Website Name -->
<div class="header">
    <h1>RealEstateFinder</h1>
</div>

<!-- Navigation Panel -->
<div class="nav-panel">
    <div class="nav-left">
        <a href="index.jsp">Dashboard</a>
        <a href="#properties">Properties</a>
        <a href="appointment.jsp">Appointments</a>
        <a href="#users">Users</a>
    </div>
    <div class="nav-right">
        <a href="#agent-portal">Agent Portal</a>
    </div>
</div>

<!-- Main Content -->
<div class="content">
    <h2>Edit Appointment</h2>
    <div class="form-container">
        <%
            // Get the appointment ID from the request parameter
            String appointmentId = request.getParameter("appointmentId");
            String agentId = "";
            String date = "";
            String time = "";

            // Hardcoded sample data (replace with database fetch later)
            if ("A001".equals(appointmentId)) {
                agentId = "AG001";
                date = "2025-05-20";
                time = "10:00";
            } else if ("A002".equals(appointmentId)) {
                agentId = "AG002";
                date = "2025-05-22";
                time = "14:00";
            }
        %>
        <form action="EditAppointmentServlet" method="post">
            <input type="hidden" name="appointmentId" value="<%= appointmentId %>">
            <label for="agentid">Agent ID</label>
            <input type="text" id="agentid" name="agentid" value="<%= agentId %>" readonly>

            <label for="date">Date</label>
            <input type="date" id="date" name="date" value="<%= date %>" required>

            <label for="time">Time</label>
            <input type="time" id="time" name="time" value="<%= time %>" required>

            <button type="submit">Save Changes</button>
            <button type="button" class="cancel-button" onclick="window.location.href='appointment.jsp'">Cancel</button>
        </form>
    </div>
</div>
</body>
</html>