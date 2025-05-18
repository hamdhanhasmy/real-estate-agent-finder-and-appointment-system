<%--
  Created by IntelliJ IDEA.
  User: Sasangi
  Date: 5/18/2025
  Time: 12:30 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Property Listings</title>
    <script src="https://cdn.tailwindcss.com"></script>

    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            color: #333;
        }

        .property {
            margin-bottom: 30px;
            border-bottom: 1px solid #e0e0e0;
            padding-bottom: 20px;
        }

        .property:last-child {
            border-bottom: none;
        }

        .property-title {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 5px;
        }

        .property-address {
            color: #666;
            margin-bottom: 15px;
        }

        .property-price {
            font-size: 22px;
            font-weight: bold;
            margin: 15px 0;
        }

        .property-details {
            list-style-type: none;
            padding: 0;
            margin: 10px 0;
        }

        .property-details li {
            display: inline-block;
            margin-right: 15px;
            color: #555;
        }

        .view-details {
            color: #0066cc;
            text-decoration: none;
            font-weight: bold;
            display: inline-block;
            margin-top: 10px;
        }

        .view-details:hover {
            text-decoration: underline;
        }

        hr {
            border: none;
            border-top: 1px solid #e0e0e0;
            margin: 20px 0;
        }
    </style>
</head>
<body>
class="bg-gray-50 p-6 font-sans">
<div class="max-w-7xl mx-auto">
    <!-- Header and Button -->
    <div class="flex items-center justify-between mb-6">
        <h1 class="text-2xl font-bold text-gray-900">Property Listings</h1>
        <button class="flex items-center gap-2 bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-lg text-sm font-medium shadow">
            <span>➕</span> Add New Property
        </button>
    </div>

    <!-- Search and Filter Bar -->
    <div class="bg-white shadow rounded-lg p-4 flex flex-col md:flex-row md:items-center gap-4">
        <!-- Search Box -->
        <div class="flex items-center w-full md:flex-1 relative">
            <input
                    type="text"
                    placeholder="Search properties by address, type, or agent..."
                    class="w-full border border-gray-300 rounded-md px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
            />
            <span class="absolute right-3 text-gray-400 pointer-events-none">
          🔍
        </span>
        </div>

        <!-- Filter Dropdown -->
        <div>
            <select
                    class="border border-gray-300 rounded-md px-4 py-2 text-sm w-full md:w-48 focus:outline-none focus:ring-2 focus:ring-blue-500"
            >
                <option>Filter by Status</option>
                <option>Available</option>
                <option>Sold</option>
                <option>Pending</option>
            </select>
        </div>
    </div>
</div>

<div class="property">
    <div class="property-title">Modern Apartment</div>
    <div class="property-address">42 Galle Road, Colombo 03</div>

    <div class="property-price">LKR 45,000,000</div>

    <ul class="property-details">
        <li>2 Beds</li>
        <li>2 Baths</li>
        <li>1,200 sqft</li>
    </ul>

    <a href="#" class="view-details">View Details</a>
</div>

<hr>

<div class="property">
    <div class="property-title">Suburban House</div>
    <div class="property-address">78 Kandy Road, Kadawatha</div>

    <div class="property-price">LKR 75,000,000</div>

    <ul class="property-details">
        <li>4 Beds</li>
        <li>3 Baths</li>
        <li>2,500 sqft</li>
    </ul>

    <a href="#" class="view-details">View Details</a>
</div>

<hr>

<div class="property">
    <div class="property-title">Downtown Loft</div>
    <div class="property-address">15 Marine Drive, Colombo 06</div>

    <div class="property-price">LKR 55,000,000</div>

    <ul class="property-details">
        <li>1 Bed</li>
        <li>1 Bath</li>
        <li>950 sqft</li>
    </ul>

    <a href="#" class="view-details">View Details</a>
</div>

</body>
</html>






