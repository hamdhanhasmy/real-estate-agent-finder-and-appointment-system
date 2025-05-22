<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>RealEstateFinder - Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #2c3e50;
            color: white;
            padding: 1em;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .website-name {
            font-size: 1.5em;
            font-weight: bold;
        }
        nav {
            display: flex;
            gap: 20px;
        }
        nav a {
            color: white;
            text-decoration: none;
            font-size: 1em;
        }
        nav a:hover {
            text-decoration: underline;
        }
        .agent-portal {
            background-color: #3498db;
            padding: 0.5em 1em;
            border-radius: 5px;
        }
        .agent-portal:hover {
            background-color: #2980b9;
        }
        .container {
            padding: 20px;
        }
    </style>
</head>
<body>
<header>
    <div class="website-name">RealEstateFinder</div>
    <nav>
        <a href="index.jsp">Dashboard</a>
        <a href="#properties">Properties</a>
        <a href="appointment.jsp">Appointments</a>
        <a href="#clients">Clients</a>
        <a href="#agent-portal" class="agent-portal">Agent Portal</a>
    </nav>
</header>
<div class="container">
    <h2>Welcome to the RealEstateFinder Dashboard</h2>
    <p>This is the main dashboard page for RealEstateFinder.</p>
</div>
</body>
</html>