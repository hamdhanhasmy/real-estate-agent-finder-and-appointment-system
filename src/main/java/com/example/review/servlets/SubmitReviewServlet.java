package com.example.review.servlets;

import com.example.review.model.ReviewManagement;
import org.example.oop_test.model.AgentReview;
import org.example.oop_test.model.ReviewManagement;
import org.example.oop_test.model.AgentManagement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/submitReview")
public class SubmitReviewServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String reviewId = request.getParameter("reviewId");
        String agentId = request.getParameter("agentId");
        String ratingStr = request.getParameter("rating");
        String headline = request.getParameter("headline");
        String comment = request.getParameter("comment");

        if (reviewId == null || reviewId.trim().isEmpty() ||
                agentId == null || agentId.trim().isEmpty() ||
                ratingStr == null || ratingStr.trim().isEmpty()) {
            response.sendRedirect("reviewList.jsp?error=Review+ID,+Agent+ID+and+rating+are+required");
            return;
        }

        try {
            int rating = Integer.parseInt(ratingStr.trim());
            if (rating < 1 || rating > 5) {
                response.sendRedirect("reviewList.jsp?error=Rating+must+be+between+1+and+5");
                return;
            }

            // Save the review
            ReviewManagement.saveReview(reviewId.trim(), agentId.trim(), rating,
                    headline != null ? headline.trim() : "",
                    comment != null ? comment.trim() : "");

            // Redirect to review list with success message
            response.sendRedirect("reviewList.jsp?success=Review+submitted+successfully");
        } catch (NumberFormatException e) {
            response.sendRedirect("reviewList.jsp?error=Invalid+rating+format");
        } catch (Exception e) {
            response.sendRedirect("reviewList.jsp?error=Failed+to+submit+review");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to the review form
        response.sendRedirect("addAgentReview.jsp");
    }
}

