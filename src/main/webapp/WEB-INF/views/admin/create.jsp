<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<%@ include file="header.jsp" %>
<body>
<div class="container">
  <div class="row justify-content-center">
    <div class="col-md-8">
      <div class="card">
        <div class="card-body">
          <h2 class="card-title mb-4">
            <i class="fas fa-user-plus me-2"></i>Create New Admin
          </h2>

          <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
              <i class="fas fa-exclamation-circle me-2"></i>${error}
              <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
          </c:if>

          <form action="${pageContext.request.contextPath}/admin" method="post" class="needs-validation" novalidate>
            <div class="mb-3">
              <label for="adminId" class="form-label">
                <i class="fas fa-id-card me-2"></i>Admin ID
              </label>
              <input type="text" class="form-control" id="adminId" name="adminId" required>
              <div class="invalid-feedback">Please provide an Admin ID.</div>
            </div>

            <div class="mb-3">
              <label for="username" class="form-label">
                <i class="fas fa-user me-2"></i>Username
              </label>
              <input type="text" class="form-control" id="username" name="username" required>
              <div class="invalid-feedback">Please provide a username.</div>
            </div>

            <div class="mb-3">
              <label for="password" class="form-label">
                <i class="fas fa-lock me-2"></i>Password
              </label>
              <div class="input-group">
                <input type="password" class="form-control" id="password" name="password" required>
                <button class="btn btn-outline-secondary" type="button" onclick="togglePassword()">
                  <i class="fas fa-eye"></i>
                </button>
              </div>
              <div class="invalid-feedback">Please provide a password.</div>
            </div>

            <div class="mb-3">
              <label for="email" class="form-label">
                <i class="fas fa-envelope me-2"></i>Email
              </label>
              <input type="email" class="form-control" id="email" name="email" required>
              <div class="invalid-feedback">Please provide a valid email.</div>
            </div>

            <div class="mb-3">
              <label for="fullName" class="form-label">
                <i class="fas fa-user-tag me-2"></i>Full Name
              </label>
              <input type="text" class="form-control" id="fullName" name="fullName" required>
              <div class="invalid-feedback">Please provide a full name.</div>
            </div>

            <div class="mb-4">
              <label for="role" class="form-label">
                <i class="fas fa-user-shield me-2"></i>Role
              </label>
              <select class="form-select" id="role" name="role" required>
                <option value="">Select Role</option>
                <option value="SUPER_ADMIN">Super Admin</option>
                <option value="ADMIN">Admin</option>
                <option value="MODERATOR">Moderator</option>
              </select>
              <div class="invalid-feedback">Please select a role.</div>
            </div>

            <div class="d-grid gap-2 d-md-flex justify-content-md-end">
              <a href="${pageContext.request.contextPath}/admin" class="btn btn-secondary me-md-2">
                <i class="fas fa-times me-1"></i>Cancel
              </a>
              <button type="submit" class="btn btn-primary">
                <i class="fas fa-save me-1"></i>Create Admin
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
  // Form validation
  (function () {
    'use strict'
    var forms = document.querySelectorAll('.needs-validation')
    Array.prototype.slice.call(forms).forEach(function (form) {
      form.addEventListener('submit', function (event) {
        if (!form.checkValidity()) {
          event.preventDefault()
          event.stopPropagation()
        }
        form.classList.add('was-validated')
      }, false)
    })
  })()

  // Password toggle
  function togglePassword() {
    const password = document.getElementById('password');
    const icon = document.querySelector('.fa-eye');
    if (password.type === 'password') {
      password.type = 'text';
      icon.classList.remove('fa-eye');
      icon.classList.add('fa-eye-slash');
    } else {
      password.type = 'password';
      icon.classList.remove('fa-eye-slash');
      icon.classList.add('fa-eye');
    }
  }
</script>
</body>
</html>