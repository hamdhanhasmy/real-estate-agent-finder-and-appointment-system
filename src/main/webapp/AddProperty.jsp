<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Property</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-5">
<div class="container">
    <h2>Add Property</h2>
    <form action="property" method="post">
        <input type="hidden" name="action" value="create"/>
        <div class="mb-3">
            <label>Title</label>
            <input type="text" name="title" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Location</label>
            <input type="text" name="location" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Price</label>
            <input type="number" name="price" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Agent Name</label>
            <input type="text" name="agentName" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Add</button>
        <a href="property" class="btn btn-secondary">Back</a>
    </form>
</div>
</body>
</html>
