<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Edit Admin</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <h2>Edit Admin</h2>

  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>

  <form action="${pageContext.request.contextPath}/admin/edit/${admin.adminId}" method="post" class="mt-4">
    <div class="mb-3">
      <label for="adminId" class="form-label">Admin ID</label>
      <input type="text" class="form-control" id="adminId" name="adminId" value="${admin.adminId}" readonly>
    </div>

    <div class="mb-3">
      <label for="username" class="form-label">Username</label>
      <input type="text" class="form-control" id="username" name="username" value="${admin.username}" required>
    </div>

    <div class="mb-3">
      <label for="password" class="form-label">Password</label>
      <input type="password" class="form-control" id="password" name="password" placeholder="Enter new password (leave blank to keep current)">
    </div>

    <div class="mb-3">
      <label for="email" class="form-label">Email</label>
      <input type="email" class="form-control" id="email" name="email" value="${admin.email}" required>
    </div>

    <div class="mb-3">
      <label for="fullName" class="form-label">Full Name</label>
      <input type="text" class="form-control" id="fullName" name="fullName" value="${admin.fullName}" required>
    </div>

    <div class="mb-3">
      <label for="role" class="form-label">Role</label>
      <select class="form-select" id="role" name="role" required>
        <option value="">Select Role</option>
        <option value="SUPER_ADMIN" ${admin.role == 'SUPER_ADMIN' ? 'selected' : ''}>Super Admin</option>
        <option value="ADMIN" ${admin.role == 'ADMIN' ? 'selected' : ''}>Admin</option>
        <option value="MODERATOR" ${admin.role == 'MODERATOR' ? 'selected' : ''}>Moderator</option>
      </select>
    </div>

    <div class="mb-3">
      <label class="form-label">Status</label>
      <div class="form-check">
        <input class="form-check-input" type="checkbox" id="isActive" name="isActive" ${admin.active ? 'checked' : ''}>
        <label class="form-check-label" for="isActive">
          Active
        </label>
      </div>
    </div>

    <div class="mb-3">
      <button type="submit" class="btn btn-primary">Update Admin</button>
      <a href="${pageContext.request.contextPath}/admin" class="btn btn-secondary">Cancel</a>
    </div>
  </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>