<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Real Estate Agent Finder - Dashboard</title>
    <style>
        /* Basic styling for header and navigation */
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
        <a href="#clients">Clients</a>
        <a href="#clients">Agents</a>
    </div>
    <div class="nav-right">
        <a href="#agent-portal">Agent Portal</a>
    </div>
</div>

<!-- Main Content -->
<div class="content">
    <h2>Welcome to the Dashboard</h2>
    <p>This is the main dashboard for RealEstateFinder. Use the navigation bar to access different sections.</p>
</div>
</body>
</html>