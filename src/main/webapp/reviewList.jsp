<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.io.*" %>
<%@ page import="java.nio.file.*" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Review List</title>
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            background-color: #f0f7f0;
            padding: 20px;
        }
        .review-container {
            max-width: 1400px;
            margin: 50px auto;
            padding: 40px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0, 128, 0, 0.1);
        }
        .page-title {
            text-align: center;
            margin-bottom: 30px;
            color: #2e7d32;
            font-size: 2.5rem;
        }
        .table {
            margin-top: 20px;
            font-size: 1.1rem;
        }
        .table thead {
            background-color: #2e7d32;
            color: white;
        }
        .table th {
            font-weight: 600;
            padding: 15px;
        }
        .table td {
            padding: 15px;
            vertical-align: middle;
        }
        .rating-stars {
            color: #ffd700;
            font-size: 1.2rem;
        }
        .action-buttons {
            display: flex;
            gap: 10px;
        }
        .btn-delete {
            background-color: #d32f2f;
            border-color: #d32f2f;
            color: white;
            padding: 6px 12px;
            font-size: 0.9rem;
        }
        .btn-delete:hover {
            background-color: #b71c1c;
            border-color: #b71c1c;
            color: white;
        }
        .btn-add {
            background-color: #2e7d32;
            border-color: #2e7d32;
            padding: 12px 25px;
            font-size: 1.2rem;
        }
        .btn-add:hover {
            background-color: #1b5e20;
            border-color: #1b5e20;
        }
    </style>
</head>
<body>
<div class="review-container">
    <h2 class="page-title">Review List</h2>

    <%
        String success = request.getParameter("success");
        String error = request.getParameter("error");
        if (success != null) {
    %>
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        <%= success %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <%
        }
        if (error != null) {
    %>
    <div class="alert alert-danger alert-dismissible fade show" role="alert">
        <%= error %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <%
        }
    %>

    <div class="d-flex justify-content-end mb-3">
        <a href="addAgentReview.jsp" class="btn btn-primary btn-add">
            <i class="fas fa-plus"></i> Add New Review
        </a>
    </div>

    <table class="table table-striped table-hover">
        <thead>
        <tr>
            <th>Review ID</th>
            <th>Agent ID</th>
            <th>Rating</th>
            <th>Headline</th>
            <th>Comment</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            String reviewDirectory = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\review_data";
            File directory = new File(reviewDirectory);
            if (directory.exists() && directory.isDirectory()) {
                File[] files = directory.listFiles((dir, name) -> name.startsWith("review_") && name.endsWith(".txt"));
                if (files != null) {
                    for (File file : files) {
                        try {
                            List<String> lines = Files.readAllLines(file.toPath());
                            String currentReviewId = "";
                            String currentAgentId = "";
                            String currentRating = "";
                            String currentHeadline = "";
                            String currentComment = "";

                            for (String line : lines) {
                                if (line.startsWith("ReviewID:")) {
                                    currentReviewId = line.substring(9).trim();
                                } else if (line.startsWith("AgentID:")) {
                                    currentAgentId = line.substring(8).trim();
                                } else if (line.startsWith("Rating:")) {
                                    currentRating = line.substring(7).trim();
                                } else if (line.startsWith("Headline:")) {
                                    currentHeadline = line.substring(9).trim();
                                } else if (line.startsWith("Comment:")) {
                                    currentComment = line.substring(8).trim();
                                } else if (line.equals("---")) {
                                    // Print the review
        %>
        <tr>
            <td><%= currentReviewId %></td>
            <td><%= currentAgentId %></td>
            <td>
                <div class="rating-stars">
                    <% for(int i = 0; i < Integer.parseInt(currentRating); i++) { %>
                    <i class="fas fa-star"></i>
                    <% } %>
                </div>
            </td>
            <td><%= currentHeadline %></td>
            <td><%= currentComment %></td>
            <td>
                <div class="action-buttons">
                    <a href="deleteReview?agentId=<%= currentAgentId %>"
                       class="btn btn-delete"
                       onclick="return confirm('Are you sure you want to delete this review?')">
                        <i class="fas fa-trash"></i> Delete
                    </a>
                </div>
            </td>
        </tr>
        <%
                                    // Reset values
                                    currentReviewId = "";
                                    currentAgentId = "";
                                    currentRating = "";
                                    currentHeadline = "";
                                    currentComment = "";
                                }
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        %>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
