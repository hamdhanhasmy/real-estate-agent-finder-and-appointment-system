<%@ page import="org.example.oop_group03_usermanagement.User" %>

<% User user = (User) session.getAttribute("user");
   if(user==null)
   {
       response.sendRedirect("UserLogin.jsp");
       return;
   }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
</head>

<body>
<div class="container mt-5">
    <div class="text-center">
        <h2 class="mb-3">Welcome, <%= user.getUsername()%></h2>
        <p class="lead">What would you like to do?</p>
    </div>

    <div class="row justify-content-center mt-4">
        <div class="col-md-6 d-grid gap-3">
            <a href="UserProfileUpdate.jsp" class="btn btn-outline-primary btn-lg">Update Profile</a>
            <a href="agentList.jsp" class="btn btn-outline-primary btn-lg">Find an Agent</a>
            <a href="PropertyList.jsp" class="btn btn-outline-primary btn-lg">Find Properties</a>
            <a href="UserLogin.jsp" class="btn btn-outline-danger btn-lg">Logout</a>\

        </div>
    </div>
</div>

</body>
</html>