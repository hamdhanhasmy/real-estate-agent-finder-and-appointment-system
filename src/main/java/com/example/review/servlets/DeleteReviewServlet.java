package com.example.review.servlets;

import org.example.oop_test.model.ReviewManagement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteReview")
public class DeleteReviewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String agentId = request.getParameter("agentId");

        if (agentId == null || agentId.trim().isEmpty()) {
            response.sendRedirect("reviewList.jsp?error=Agent+ID+is+required");
            return;
        }

        try {
            boolean deleted = ReviewManagement.deleteReview(agentId.trim());
            if (deleted) {
                response.sendRedirect("reviewList.jsp?success=Review+deleted+successfully");
            } else {
                response.sendRedirect("reviewList.jsp?error=Review+not+found");
            }
        } catch (Exception e) {
            response.sendRedirect("reviewList.jsp?error=Failed+to+delete+review");
        }
    }
}
