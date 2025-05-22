<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>REAFAS - Real Estate Agent Finder & Appointment System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --navy-blue: #1a2b4c;
            --soft-gold: #d4af37;
            --slate-gray: #4a5568;
            --light-gray: #f7fafc;
        }

        body {
            font-family: 'Inter', sans-serif;
            color: var(--navy-blue);
        }

        /* Header & Navigation */
        .navbar {
            background-color: white;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            padding: 1rem 0;
        }

        .navbar-brand {
            font-weight: 700;
            color: var(--navy-blue);
        }

        .nav-link {
            color: var(--navy-blue);
            font-weight: 500;
            margin: 0 1rem;
            transition: color 0.3s ease;
        }

        .nav-link:hover {
            color: var(--soft-gold);
        }

        /* Hero Section */
        .hero {
            background: linear-gradient(rgba(26, 43, 76, 0.7), rgba(26, 43, 76, 0.7)),
            url('https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?ixlib=rb-1.2.1&auto=format&fit=crop&w=1950&q=80');
            background-size: cover;
            background-position: center;
            height: 80vh;
            display: flex;
            align-items: center;
            color: white;
        }

        .hero-content {
            max-width: 800px;
            margin: 0 auto;
            text-align: center;
        }

        .hero h1 {
            font-size: 3.5rem;
            font-weight: 700;
            margin-bottom: 1rem;
        }

        .hero p {
            font-size: 1.5rem;
            margin-bottom: 2rem;
        }

        .search-bar {
            background: white;
            padding: 0.5rem;
            border-radius: 50px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }

        /* How It Works Section */
        .how-it-works {
            padding: 5rem 0;
            background-color: var(--light-gray);
        }

        .step-card {
            text-align: center;
            padding: 2rem;
            transition: transform 0.3s ease;
        }

        .step-card:hover {
            transform: translateY(-10px);
        }

        .step-icon {
            width: 80px;
            height: 80px;
            background: var(--navy-blue);
            color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 1.5rem;
            font-size: 2rem;
        }

        /* Featured Agents Section */
        .featured-agents {
            padding: 5rem 0;
        }

        .agent-card {
            border: none;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
            transition: transform 0.3s ease;
        }

        .agent-card:hover {
            transform: translateY(-5px);
        }

        .agent-image {
            height: 250px;
            object-fit: cover;
        }

        .agent-rating {
            color: var(--soft-gold);
        }

        /* Map Section */
        .map-section {
            height: 500px;
            background-color: var(--light-gray);
        }

        /* Featured Properties */
        .property-card {
            position: relative;
            border-radius: 15px;
            overflow: hidden;
            margin-bottom: 2rem;
        }

        .property-image {
            height: 300px;
            object-fit: cover;
        }

        .property-price {
            position: absolute;
            bottom: 20px;
            right: 20px;
            background: var(--soft-gold);
            color: white;
            padding: 0.5rem 1rem;
            border-radius: 25px;
            font-weight: 600;
        }

        /* Testimonials */
        .testimonials {
            background-color: var(--navy-blue);
            color: white;
            padding: 5rem 0;
        }

        .testimonial-card {
            background: rgba(255,255,255,0.1);
            border-radius: 15px;
            padding: 2rem;
            margin: 1rem;
        }

        /* CTA Banner */
        .cta-banner {
            background: linear-gradient(45deg, var(--navy-blue), var(--slate-gray));
            color: white;
            padding: 4rem 0;
            text-align: center;
        }

        /* Footer */
        footer {
            background-color: var(--navy-blue);
            color: white;
            padding: 4rem 0 2rem;
        }

        .footer-link {
            color: white;
            text-decoration: none;
            transition: color 0.3s ease;
        }

        .footer-link:hover {
            color: var(--soft-gold);
        }

        .social-icon {
            width: 40px;
            height: 40px;
            background: rgba(255,255,255,0.1);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 0.5rem;
            transition: background-color 0.3s ease;
        }

        .social-icon:hover {
            background: var(--soft-gold);
        }
    </style>
</head>
<body>
<!-- Navigation -->
<nav class="navbar navbar-expand-lg navbar-light fixed-top">
    <div class="container">
        <a class="navbar-brand" href="#">
            <i class="fas fa-building me-2"></i>REAFAS
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="#">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="UserRegister.jsp">Login</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Find an Agent</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Properties</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">About</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Contact Us</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- Hero Section -->
<section class="hero">
    <div class="container">
        <div class="hero-content">
            <h1>Find Your Perfect Real Estate Agent</h1>
            <p>Connect. Book. Move In.</p>
            <a href="#" class="btn btn-light btn-lg px-5 py-3" style="font-size: 1.2rem; border-radius: 50px;">
                </i>Book an Appointment
            </a>
        </div>
    </div>
</section>

<!-- How It Works -->
<section class="how-it-works">
    <div class="container">
        <h2 class="text-center mb-5">How It Works</h2>
        <div class="row">
            <div class="col-md-4">
                <div class="step-card">
                    <div class="step-icon">
                        <i class="fas fa-search"></i>
                    </div>
                    <h3>Find</h3>
                    <p>Browse through our curated list of professional real estate agents</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="step-card">
                    <div class="step-icon">
                        <i class="fas fa-comments"></i>
                    </div>
                    <h3>Connect</h3>
                    <p>Review agent profiles and connect with the perfect match</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="step-card">
                    <div class="step-icon">
                        <i class="fas fa-calendar-check"></i>
                    </div>
                    <h3>Book</h3>
                    <p>Schedule appointments directly through our platform</p>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- Featured Agents -->
<section class="featured-agents">
    <div class="container">
        <h2 class="text-center mb-5">Featured Agents</h2>
        <div class="row">
            <div class="col-md-4 mb-4">
                <div class="card agent-card">
                    <img src="https://images.unsplash.com/photo-1560250097-0b93528c311a?ixlib=rb-1.2.1&auto=format&fit=crop&w=500&q=80" class="agent-image" alt="Agent">
                    <div class="card-body">
                        <h5 class="card-title">John Smith</h5>
                        <p class="card-text">Luxury Home Specialist</p>
                        <div class="agent-rating mb-3">
                            <i class="fas fa-star"></i>
                            <i class="fas fa-star"></i>
                            <i class="fas fa-star"></i>
                            <i class="fas fa-star"></i>
                            <i class="fas fa-star-half-alt"></i>
                            <span class="ms-2">4.5</span>
                        </div>
                        <a href="#" class="btn btn-primary w-100">Book Appointment</a>
                    </div>
                </div>
            </div>
            <!-- Add more agent cards here -->
        </div>
    </div>
</section>

<!-- Interactive Map -->
<section class="map-section">
    <div class="container h-100">
        <div class="row h-100 align-items-center">
            <div class="col-12 text-center">
                <h2 class="mb-4">Find Agents Near You</h2>
                <div id="map" style="height: 400px; background-color: #eee;">
                    <!-- Map will be integrated here -->
                </div>
            </div>
        </div>
    </div>
</section>

<!-- Featured Properties -->
<section class="featured-properties py-5">
    <div class="container">
        <h2 class="text-center mb-5">Featured Properties</h2>
        <div class="row">
            <div class="col-md-4">
                <div class="property-card">
                    <img src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c?ixlib=rb-1.2.1&auto=format&fit=crop&w=500&q=80" class="property-image w-100" alt="Property">
                    <div class="property-price">$1,250,000</div>
                </div>
            </div>
            <!-- Add more property cards here -->
        </div>
    </div>
</section>

<!-- Testimonials -->
<section class="testimonials">
    <div class="container">
        <h2 class="text-center mb-5">What Our Clients Say</h2>
        <div class="row">
            <div class="col-md-4">
                <div class="testimonial-card">
                    <div class="mb-3">
                        <i class="fas fa-star text-warning"></i>
                        <i class="fas fa-star text-warning"></i>
                        <i class="fas fa-star text-warning"></i>
                        <i class="fas fa-star text-warning"></i>
                        <i class="fas fa-star text-warning"></i>
                    </div>
                    <p class="mb-3">"Found my dream home thanks to REAFAS. The agent matching was spot on!"</p>
                    <h5>- Sarah Johnson</h5>
                </div>
            </div>
            <!-- Add more testimonials here -->
        </div>
    </div>
</section>

<!-- CTA Banner -->
<section class="cta-banner">
    <div class="container">
        <h2 class="mb-4">Ready to start?</h2>
        <p class="mb-4">Book your first appointment now and find your perfect real estate agent.</p>
        <a href="#" class="btn btn-light btn-lg">Get Started</a>
    </div>
</section>

<!-- Footer -->
<footer>
    <div class="container">
        <div class="row">
            <div class="col-md-4 mb-4">
                <h5 class="mb-3">REAFAS</h5>
                <p>Your trusted platform for finding the perfect real estate agent.</p>
                <div class="d-flex mt-3">
                    <a href="#" class="social-icon">
                        <i class="fab fa-facebook-f"></i>
                    </a>
                    <a href="#" class="social-icon">
                        <i class="fab fa-twitter"></i>
                    </a>
                    <a href="#" class="social-icon">
                        <i class="fab fa-instagram"></i>
                    </a>
                    <a href="#" class="social-icon">
                        <i class="fab fa-linkedin-in"></i>
                    </a>
                </div>
            </div>
            <div class="col-md-2 mb-4">
                <h5 class="mb-3">Quick Links</h5>
                <ul class="list-unstyled">
                    <li><a href="#" class="footer-link">Home</a></li>
                    <li><a href="#" class="footer-link">About</a></li>
                    <li><a href="#" class="footer-link">Agents</a></li>
                    <li><a href="#" class="footer-link">Properties</a></li>
                </ul>
            </div>
            <div class="col-md-3 mb-4">
                <h5 class="mb-3">Contact Us</h5>
                <ul class="list-unstyled">
                    <li><i class="fas fa-phone me-2"></i>+1 234 567 890</li>
                    <li><i class="fas fa-envelope me-2"></i>info@reafas.com</li>
                    <li><i class="fas fa-map-marker-alt me-2"></i>123 Real Estate St, City</li>
                </ul>
            </div>
            <div class="col-md-3 mb-4">
                <h5 class="mb-3">Newsletter</h5>
                <p>Subscribe to our newsletter for updates.</p>
                <form>
                    <div class="input-group">
                        <input type="email" class="form-control" placeholder="Your email">
                        <button class="btn btn-light" type="submit">Subscribe</button>
                    </div>
                </form>
            </div>
        </div>
        <hr class="mt-4 mb-4">
        <div class="row">
            <div class="col-12 text-center">
                <p class="mb-0">&copy; 2024 REAFAS. All rights reserved.</p>
            </div>
        </div>
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>