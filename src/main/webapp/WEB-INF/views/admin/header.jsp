<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<head>
  <title>Real Estate Admin Panel</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
  <style>
    :root {
      --primary-color: #2c3e50;
      --secondary-color: #3498db;
      --accent-color: #e74c3c;
    }

    body {
      background-color: #f8f9fa;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    .navbar {
      background-color: var(--primary-color) !important;
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }

    .navbar-brand {
      color: white !important;
      font-weight: 600;
      font-size: 1.5rem;
    }

    .card {
      border: none;
      border-radius: 10px;
      box-shadow: 0 0 15px rgba(0,0,0,0.1);
      transition: transform 0.3s ease;
    }

    .card:hover {
      transform: translateY(-5px);
    }

    .btn-primary {
      background-color: var(--secondary-color);
      border: none;
      padding: 8px 20px;
      border-radius: 5px;
    }

    .btn-primary:hover {
      background-color: #2980b9;
    }

    .table {
      background-color: white;
      border-radius: 10px;
      overflow: hidden;
    }

    .table thead th {
      background-color: var(--primary-color);
      color: white;
      border: none;
    }

    .badge {
      padding: 8px 12px;
      border-radius: 20px;
    }

    .form-control {
      border-radius: 5px;
      padding: 10px 15px;
      border: 1px solid #ddd;
    }

    .form-control:focus {
      box-shadow: 0 0 0 0.2rem rgba(52, 152, 219, 0.25);
    }
  </style>
</head>
<nav class="navbar navbar-expand-lg navbar-dark mb-4">
  <div class="container">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/admin">
      <i class="fas fa-building me-2"></i>Real Estate Admin
    </a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item">
          <a class="nav-link text-white" href="${pageContext.request.contextPath}/admin">
            <i class="fas fa-users me-1"></i> Admins
          </a>
        </li>
      </ul>
    </div>
  </div>
</nav>