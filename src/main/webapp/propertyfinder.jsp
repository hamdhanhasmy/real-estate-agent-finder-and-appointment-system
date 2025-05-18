<%--
  Created by IntelliJ IDEA.
  User: Sasangi
  Date: 5/18/2025
  Time: 12:28 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>RealEstateFinder</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
        }

        .navbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #ffffff;
            padding: 15px 30px;
            box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);
        }

        .logo {
            font-size: 20px;
            font-weight: bold;
            color: #3366cc;
        }

        .nav-links {
            display: flex;
            gap: 30px;
            font-size: 16px;
        }

        .nav-links a {
            text-decoration: none;
            color: #333;
            transition: color 0.3s ease;
        }

        .nav-links a:hover {
            color: #3366cc;
        }

        .user-section {
            display: flex;
            align-items: center;
            gap: 10px;
            font-size: 14px;
            color: #333;
        }

        .user-icon {
            width: 30px;
            height: 30px;
            background-color: #ccc;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
        }
    </style>
</head>

<body>

<div class="navbar">
    <div class="logo">RealEstateFinder</div>
    <div class="nav-links">
        <a href="#">All Properties</a>
        <a href="#">Add Property</a>
        <a href="#">Property Details</a>
    </div>
    <div class="user-section">
        <span>Admin User</span>
        <div class="user-icon">👤</div>
    </div>
</div>

</body>

</html>



