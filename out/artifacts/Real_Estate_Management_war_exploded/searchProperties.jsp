<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Search Properties</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-5">
<div class="container">
    <h2>Search Properties</h2>
    <form action="property" method="post">
        <input type="hidden" name="action" value="search"/>
        <div class="mb-3">
            <label>Location</label>
            <input type="text" name="location" class="form-control">
        </div>
        <div class="mb-3">
            <label>Min Price</label>
            <input type="number" name="minPrice" value="0" class="form-control">
        </div>
        <div class="mb-3">
            <label>Max Price</label>
            <input type="number" name="maxPrice" value="10000" class="form-control">
        </div>
        <button type="submit" class="btn btn-primary">Search</button>
        <a href="index.jsp" class="btn btn-secondary">Back</a>
    </form>
</div>
</body>
</html>
