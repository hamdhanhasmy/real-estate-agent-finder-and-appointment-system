 <%--
  Created by IntelliJ IDEA.
  User: Sasangi
  Date: 5/20/2025
  Time: 10:40 AM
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
            <title>Property Listings</title>
            <script src="https://cdn.tailwindcss.com"></script>
        </head>
        <body class="bg-gray-50 min-h-screen">
        <!-- Navbar -->
        <nav class="bg-white shadow px-8 py-4 flex items-center justify-between">
            <div class="flex items-center gap-8">
                <span class="text-2xl font-bold text-blue-700">RealEstateFinder</span>
                <a href="#" class="text-gray-700 hover:text-blue-700">All Properties</a>
                <a href="#" class="text-gray-700 hover:text-blue-700">Add Property</a>
                <a href="#" class="text-gray-700 hover:text-blue-700">Property Details</a>
            </div>
            <div class="flex items-center gap-2">
                <span class="text-gray-700">Admin User</span>
                <span class="bg-gray-200 rounded-full w-8 h-8 flex items-center justify-center text-xl"> <svg fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24" class="w-6 h-6"><circle cx="12" cy="8" r="4"/><path d="M4 20c0-4 4-7 8-7s8 3 8 7"/></svg> </span>
            </div>
        </nav>

        <main class="max-w-7xl mx-auto px-4 py-8">
            <div class="flex items-center justify-between mb-6">
                <h1 class="text-3xl font-bold">Property Listings</h1>
                <button class="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded-lg font-medium flex items-center gap-2">
                    <span class="text-xl">+</span> Add New Property
                </button>
            </div>

            <!-- Search and Filter -->
            <div class="flex flex-col md:flex-row gap-4 mb-8">
                <input type="text" placeholder="Search properties by address, type, or agent..." class="flex-1 border border-gray-300 rounded-md px-4 py-2 text-sm focus:ring-2 focus:ring-blue-500" />
                <select class="border border-gray-300 rounded-md px-4 py-2 text-sm w-full md:w-60 focus:ring-2 focus:ring-blue-500">
                    <option>Filter by Status</option>
                    <option>Active</option>
                    <option>Pending</option>
                    <option>Sold</option>
                </select>
            </div>

            <!-- Property Cards -->
            <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
                <!-- Card 1 -->
                <div class="bg-white rounded-xl shadow p-4 relative">
                    <span class="absolute top-4 right-4 bg-green-100 text-green-700 text-xs px-3 py-1 rounded-full">Active</span>
                    <div class="flex flex-col items-center justify-center h-48 bg-gray-100 rounded-lg mb-4">
                        <svg class="w-24 h-24 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div>
                        <div class="font-semibold text-lg">Modern Apartment</div>
                        <div class="text-gray-500 text-sm mb-2">123 Main St, Anytown, CA</div>
                        <div class="text-blue-600 font-bold text-xl mb-2">$450,000</div>
                        <div class="flex gap-4 text-gray-600 text-sm mb-2">
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M8 11h8M8 15h8M8 7h8M4 21V3h16v18"/></svg>2 Beds</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M9 21V9h6v12"/></svg>2 Baths</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M4 21V3h16v18"/></svg>1,200 sqft</span>
                        </div>
                        <div class="flex items-center gap-4 mt-2">
                            <a href="#" class="text-blue-600 flex items-center gap-1 text-sm hover:underline"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg>View Details</a>
                            <button class="text-blue-600 hover:text-blue-800"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M15.232 5.232l3.536 3.536M9 11l6 6M3 21h18"/></svg></button>
                            <button class="text-red-500 hover:text-red-700"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 7V5a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v2"/></svg></button>
                        </div>
                    </div>
                </div>
                <!-- Card 2 -->
                <div class="bg-white rounded-xl shadow p-4 relative">
                    <span class="absolute top-4 right-4 bg-yellow-100 text-yellow-700 text-xs px-3 py-1 rounded-full">Pending</span>
                    <div class="flex flex-col items-center justify-center h-48 bg-gray-100 rounded-lg mb-4">
                        <svg class="w-24 h-24 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div>
                        <div class="font-semibold text-lg">Suburban House</div>
                        <div class="text-gray-500 text-sm mb-2">456 Oak Ave, Somewhere, CA</div>
                        <div class="text-blue-600 font-bold text-xl mb-2">$750,000</div>
                        <div class="flex gap-4 text-gray-600 text-sm mb-2">
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M8 11h8M8 15h8M8 7h8M4 21V3h16v18"/></svg>4 Beds</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M9 21V9h6v12"/></svg>3 Baths</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M4 21V3h16v18"/></svg>2,500 sqft</span>
                        </div>
                        <div class="flex items-center gap-4 mt-2">
                            <a href="#" class="text-blue-600 flex items-center gap-1 text-sm hover:underline"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg>View Details</a>
                            <button class="text-blue-600 hover:text-blue-800"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M15.232 5.232l3.536 3.536M9 11l6 6M3 21h18"/></svg></button>
                            <button class="text-red-500 hover:text-red-700"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 7V5a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v2"/></svg></button>
                        </div>
                    </div>
                </div>
                <!-- Card 3 -->
                <div class="bg-white rounded-xl shadow p-4 relative">
                    <span class="absolute top-4 right-4 bg-blue-100 text-blue-700 text-xs px-3 py-1 rounded-full">Sold</span>
                    <div class="flex flex-col items-center justify-center h-48 bg-gray-100 rounded-lg mb-4">
                        <svg class="w-24 h-24 text-gray-300" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                            <path d="M3 12l9-9 9 9" />
                            <path d="M9 21V9h6v12" />
                        </svg>
                    </div>
                    <div>
                        <div class="font-semibold text-lg">Downtown Loft</div>
                        <div class="text-gray-500 text-sm mb-2">789 Center St, Metropolis, CA</div>
                        <div class="text-blue-600 font-bold text-xl mb-2">$550,000</div>
                        <div class="flex gap-4 text-gray-600 text-sm mb-2">
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M8 11h8M8 15h8M8 7h8M4 21V3h16v18"/></svg>1 Bed</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M9 21V9h6v12"/></svg>1 Bath</span>
                            <span><svg class="inline w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M4 21V3h16v18"/></svg>950 sqft</span>
                        </div>
                        <div class="flex items-center gap-4 mt-2">
                            <a href="#" class="text-blue-600 flex items-center gap-1 text-sm hover:underline"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg>View Details</a>
                            <button class="text-blue-600 hover:text-blue-800"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M15.232 5.232l3.536 3.536M9 11l6 6M3 21h18"/></svg></button>
                            <button class="text-red-500 hover:text-red-700"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 7V5a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v2"/></svg></button>
                        </div>
                    </div>
                </div>
            </div>
        </main>
        </body>
        </html>


    </head>
<body>

</body>
</html>
