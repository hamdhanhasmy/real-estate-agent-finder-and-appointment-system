<%--
  Created by IntelliJ IDEA.
  User: Sasangi
  Date: 5/20/2025
  Time: 10:23 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
        <title>Property Details</title>
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-50 min-h-screen flex items-center justify-center">
    <div class="bg-white rounded-2xl shadow-lg p-8 w-full max-w-6xl mt-6 mb-6">
        <!-- Header -->
        <div class="flex flex-col md:flex-row md:items-center md:justify-between mb-4">
            <h1 class="text-3xl font-bold mb-2 md:mb-0">Modern Apartment</h1>
            <div class="flex items-center gap-3">
                <span class="bg-green-100 text-green-700 text-sm px-3 py-1 rounded-full">Active</span>
                <span class="text-2xl font-bold text-blue-700">$450,000</span>
            </div>
        </div>
        <!-- Main Content -->
        <div class="flex flex-col md:flex-row gap-6">
            <!-- Left: Images and Tabs -->
            <div class="flex-1">
                <!-- Main Image -->
                <div class="bg-gray-200 rounded-xl flex items-center justify-center h-64 mb-4">
                    <svg class="w-40 h-40 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                        <path d="M3 12l9-9 9 9" />
                        <path d="M9 21V9h6v12" />
                    </svg>
                </div>
                <!-- Thumbnails -->
                <div class="flex gap-4 mb-4">
                    <div class="bg-gray-200 rounded-lg flex items-center justify-center h-20 w-32">
                        <svg class="w-12 h-12 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div class="bg-gray-200 rounded-lg flex items-center justify-center h-20 w-32">
                        <svg class="w-12 h-12 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div class="bg-gray-200 rounded-lg flex items-center justify-center h-20 w-32">
                        <svg class="w-12 h-12 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div class="bg-gray-200 rounded-lg flex items-center justify-center h-20 w-32">
                        <svg class="w-12 h-12 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                </div>
                <!-- Tabs -->
                <div class="border-b border-gray-200 mb-4">
                    <nav class="flex gap-8">
                        <button class="py-2 border-b-2 border-blue-600 text-blue-600 font-medium focus:outline-none">Description</button>
                        <button class="py-2 text-gray-600 hover:text-blue-600 focus:outline-none">Features</button>
                        <button class="py-2 text-gray-600 hover:text-blue-600 focus:outline-none">Location</button>
                    </nav>
                </div>
                <!-- Description Content -->
                <div class="mb-6">
                    <p class="mb-3">
                        This beautiful modern apartment is located in the heart of the city, offering convenience and luxury living. The open floor plan features a spacious living area with large windows that allow natural light to flood the space. The kitchen is equipped with stainless steel appliances and granite countertops.
                    </p>
                    <p class="mb-3">
                        The master bedroom includes a walk-in closet and an en-suite bathroom with a soaking tub. The second bedroom is perfect for guests or can be used as a home office. Additional features include in-unit laundry, central air conditioning, and a private balcony with city views.
                    </p>
                    <p>
                        Building amenities include a fitness center, rooftop terrace, and 24-hour security. Located within walking distance to restaurants, shops, and public transportation.
                    </p>
                </div>
                <!-- Back and Action Buttons -->
                <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
                    <a href="#" class="inline-flex items-center gap-2 bg-gray-500 hover:bg-gray-600 text-white px-5 py-2 rounded-md font-medium w-fit">
                        <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24"><path d="M15 19l-7-7 7-7"/></svg>
                        Back to Listings
                    </a>
                    <div class="flex gap-4">
                        <button class="inline-flex items-center gap-2 bg-blue-600 hover:bg-blue-700 text-white px-5 py-2 rounded-md font-medium">
                            <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24"><path d="M12 20h9"/></svg>
                            Edit Property
                        </button>
                        <button class="inline-flex items-center gap-2 bg-red-500 hover:bg-red-600 text-white px-5 py-2 rounded-md font-medium">
                            <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24"><path d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 7V5a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v2"/></svg>
                            Delete Property
                        </button>
                    </div>
                </div>
            </div>
            <!-- Right: Details and Agent -->
            <div class="w-full md:w-96 flex flex-col gap-6">
                <!-- Property Details -->
                <div class="bg-gray-100 rounded-xl p-6 mb-2">
                    <h2 class="font-semibold text-xl mb-4">Property Details</h2>
                    <div class="flex justify-between mb-2"><span>Property ID:</span><span class="font-medium">#P001</span></div>
                    <div class="flex justify-between mb-2"><span>Property Type:</span><span class="font-semibold">Apartment</span></div>
                    <div class="flex justify-between mb-2"><span>Bedrooms:</span><span class="font-semibold">2</span></div>
                    <div class="flex justify-between mb-2"><span>Bathrooms:</span><span class="font-semibold">2</span></div>
                    <div class="flex justify-between mb-2"><span>Square Footage:</span><span class="font-semibold">1,200 sqft</span></div>
                    <div class="flex justify-between"><span>Year Built:</span><span class="font-semibold">2018</span></div>
                </div>
                <!-- Listing Agent -->
                <div class="bg-gray-100 rounded-xl p-6 mb-2">
                    <h2 class="font-semibold text-xl mb-4">Listing Agent</h2>
                    <div class="flex items-center gap-3 mb-3">
            <span class="bg-blue-100 text-blue-600 rounded-full p-2">
              <svg class="w-7 h-7" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                <circle cx="12" cy="8" r="4"/>
                <path d="M4 20c0-4 4-7 8-7s8 3 8 7"/>
              </svg>
            </span>
                        <div>
                            <div class="font-semibold">John Smith</div>
                            <div class="text-gray-500 text-sm">(555) 123-4567</div>
                        </div>
                    </div>
                    <button class="w-full bg-blue-600 hover:bg-blue-700 text-white py-2 rounded-md font-medium">Contact Agent</button>
                </div>
                <!-- Location -->
                <div class="bg-gray-100 rounded-xl p-6">
                    <h2 class="font-semibold text-xl mb-4">Location</h2>
                    <div class="bg-gray-200 rounded-lg flex items-center justify-center h-32 mb-3">
                        <svg class="w-16 h-16 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <circle cx="12" cy="10" r="3"/>
                            <path d="M12 2C7 2 2 7 2 12c0 5 10 10 10 10s10-5 10-10c0-5-5-10-10-10z"/>
                        </svg>
                    </div>
                    <div class="text-gray-700">123 Main St, Anytown, CA</div>
                </div>
            </div>
        </div>
    </div>
    </body>
    </html>
</head>
<body>

</body>
</html>
