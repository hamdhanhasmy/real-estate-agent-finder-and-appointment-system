<%@ page import="java.util.*, com.example.realestatemanagement.Property" %>
<%
    List<Property> properties = (List<Property>) request.getAttribute("properties");
%>
<!DOCTYPE html>
<html>
<head>
    <title>List of Properties</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-5">
<div class="container">
    <h2>All Properties</h2>
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>ID</th><th>Title</th><th>Location</th><th>Price</th><th>Agent</th><th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <% for (Property p : properties) { %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getTitle() %></td>
            <td><%= p.getLocation() %></td>
            <td>$<%= p.getPrice() %></td>
            <td><%= p.getAgentName() %></td>
            <td>
                <a href="property?action=edit&id=<%= p.getId() %>" class="btn btn-warning btn-sm">Edit</a>
                <a href="property?action=delete&id=<%= p.getId() %>" class="btn btn-danger btn-sm">Delete</a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <a href="index.jsp" class="btn btn-secondary">Home</a>
</div>
</body>
</html>
