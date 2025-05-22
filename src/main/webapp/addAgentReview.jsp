<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Agent Review</title>
    <link rel="stylesheet" href="CSS/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        body {
            background-color: #f0f7f0;
            padding: 20px;
        }
        .review-container {
            max-width: 600px;
            margin: 50px auto;
            padding: 40px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0, 128, 0, 0.1);
        }
        .form-title {
            text-align: center;
            margin-bottom: 30px;
            color: #2e7d32;
        }
        .form-group {
            margin-bottom: 25px;
        }
        .rating-group {
            display: flex;
            flex-direction: row-reverse;
            justify-content: flex-end;
        }
        .rating-group input {
            display: none;
        }
        .rating-group label {
            cursor: pointer;
            padding: 5px;
            font-size: 25px;
            color: #ddd;
        }
        .rating-group label:hover,
        .rating-group label:hover ~ label,
        .rating-group input:checked ~ label {
            color: #ffd700;
        }
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }
        .submit-btn {
            flex: 1;
            padding: 12px;
            font-weight: 600;
            background-color: #2e7d32;
            border-color: #2e7d32;
        }
        .submit-btn:hover {
            background-color: #1b5e20;
            border-color: #1b5e20;
        }
        .cancel-btn {
            flex: 1;
            padding: 12px;
            font-weight: 600;
            background-color: #81c784;
            border-color: #81c784;
        }
        .cancel-btn:hover {
            background-color: #66bb6a;
            border-color: #66bb6a;
        }
        .error-message {
            color: #d32f2f;
            font-size: 0.875rem;
            margin-top: 5px;
            display: none;
        }
    </style>
</head>
<body>
<div class="review-container">
    <h2 class="form-title">Add Agent Review</h2>

    <form id="reviewForm" action="submitReview" method="POST" onsubmit="return validateAndSubmit(event)">
        <!-- Review ID Field -->
        <div class="form-group">
            <label for="reviewId" class="form-label">Review ID</label>
            <input type="text" class="form-control" id="reviewId" name="reviewId" required>
            <div id="reviewIdError" class="error-message">Please enter a valid Review ID</div>
        </div>

        <!-- Agent ID Field -->
        <div class="form-group">
            <label for="agentId" class="form-label">Agent ID</label>
            <input type="text" class="form-control" id="agentId" name="agentId"
                   value="<%= request.getParameter("agentId") != null ? request.getParameter("agentId") : "" %>" required>
            <div id="agentIdError" class="error-message">Please enter a valid Agent ID</div>
        </div>

        <!-- Rating Field -->
        <div class="form-group">
            <label class="form-label">Rating</label>
            <div class="rating-group">
                <input type="radio" id="star5" name="rating" value="5" required>
                <label for="star5" title="5 stars"><i class="fas fa-star"></i></label>

                <input type="radio" id="star4" name="rating" value="4">
                <label for="star4" title="4 stars"><i class="fas fa-star"></i></label>

                <input type="radio" id="star3" name="rating" value="3">
                <label for="star3" title="3 stars"><i class="fas fa-star"></i></label>

                <input type="radio" id="star2" name="rating" value="2">
                <label for="star2" title="2 stars"><i class="fas fa-star"></i></label>

                <input type="radio" id="star1" name="rating" value="1">
                <label for="star1" title="1 star"><i class="fas fa-star"></i></label>
            </div>
            <div id="ratingError" class="error-message">Please select a rating</div>
        </div>

        <!-- Headline Field -->
        <div class="form-group">
            <label for="headline" class="form-label">Headline</label>
            <input type="text" class="form-control" id="headline" name="headline" required
                   placeholder="Enter a brief headline for your review">
            <div id="headlineError" class="error-message">Please enter a headline</div>
        </div>

        <!-- Comment Field -->
        <div class="form-group">
            <label for="comment" class="form-label">Comment</label>
            <textarea class="form-control" id="comment" name="comment" rows="4" required
                      placeholder="Share your experience with this agent"></textarea>
            <div id="commentError" class="error-message">Please enter your comment</div>
        </div>

        <!-- Action Buttons -->
        <div class="button-group">
            <button type="submit" class="btn btn-primary submit-btn">Submit Review</button>
            <a href="agentList" class="btn btn-secondary cancel-btn">Cancel</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
<script>
    function validateAndSubmit(e) {
        e.preventDefault();
        let isValid = true;

        // Review ID validation
        const reviewId = document.getElementById('reviewId').value.trim();
        if (!reviewId) {
            document.getElementById('reviewIdError').style.display = 'block';
            isValid = false;
        } else {
            document.getElementById('reviewIdError').style.display = 'none';
        }

        // Agent ID validation
        const agentId = document.getElementById('agentId').value.trim();
        if (!agentId) {
            document.getElementById('agentIdError').style.display = 'block';
            isValid = false;
        } else {
            document.getElementById('agentIdError').style.display = 'none';
        }

        // Rating validation
        const rating = document.querySelector('input[name="rating"]:checked');
        if (!rating) {
            document.getElementById('ratingError').style.display = 'block';
            isValid = false;
        } else {
            document.getElementById('ratingError').style.display = 'none';
        }

        // Headline validation
        const headline = document.getElementById('headline').value.trim();
        if (!headline) {
            document.getElementById('headlineError').style.display = 'block';
            isValid = false;
        } else {
            document.getElementById('headlineError').style.display = 'none';
        }

        // Comment validation
        const comment = document.getElementById('comment').value.trim();
        if (!comment) {
            document.getElementById('commentError').style.display = 'block';
            isValid = false;
        } else {
            document.getElementById('commentError').style.display = 'none';
        }

        if (isValid) {
            // Submit the form
            document.getElementById('reviewForm').submit();
            // Redirect to review list with success message
            window.location.href = 'reviewList.jsp?success=Review+submitted+successfully';
        }
        return false;
    }
</script>
</body>
</html>
