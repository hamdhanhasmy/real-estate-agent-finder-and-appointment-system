<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.realestatemanagement.Property" %>
<%
    Property p = (Property) request.getAttribute("property");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Property</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-5">
<div class="container">
    <h2>Update Property</h2>
    <form action="property" method="post">
        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="<%= p.getId() %>"/>
        <div class="mb-3">
            <label>Title</label>
            <input type="text" name="title" value="<%= p.getTitle() %>" class="form-control">
        </div>
        <div class="mb-3">
            <label>Location</label>
            <input type="text" name="location" value="<%= p.getLocation() %>" class="form-control">
        </div>
        <div class="mb-3">
            <label>Price</label>
            <input type="number" name="price" value="<%= p.getPrice() %>" class="form-control">
        </div>
        <div class="mb-3">
            <label>Agent Name</label>
            <input type="text" name="agentName" value="<%= p.getAgentName() %>" class="form-control">
        </div>
        <button type="submit" class="btn btn-success">Update</button>
        <a href="property" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
