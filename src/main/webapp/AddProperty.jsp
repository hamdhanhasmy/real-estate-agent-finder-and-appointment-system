<%--
  Created by IntelliJ IDEA.
  User: Sasangi
  Date: 5/20/2025
  Time: 10:13 AM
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
        <title>Add New Property</title>
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-50 min-h-screen flex items-center justify-center">
    <div class="bg-white rounded-2xl shadow-lg p-10 w-full max-w-3xl">
        <h1 class="text-3xl font-bold text-center mb-8">Add New Property</h1>
        <form>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-4">
                <div>
                    <label class="block font-medium mb-1">Property Title</label>
                    <input type="text" placeholder="Enter property title" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
                </div>
                <div>
                    <label class="block font-medium mb-1">Property Type</label>
                    <select class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500">
                        <option>Select property type</option>
                        <option>Apartment</option>
                        <option>House</option>
                        <option>Loft</option>
                        <option>Villa</option>
                    </select>
                </div>
            </div>
            <div class="mb-4">
                <label class="block font-medium mb-1">Address</label>
                <input type="text" placeholder="Enter full address" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
            </div>
            <div class="grid grid-cols-1 md:grid-cols-3 gap-6 mb-4">
                <div>
                    <label class="block font-medium mb-1">Price ($)</label>
                    <input type="number" placeholder="Enter price" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
                </div>
                <div>
                    <label class="block font-medium mb-1">Status</label>
                    <select class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500">
                        <option>Active</option>
                        <option>Pending</option>
                        <option>Sold</option>
                    </select>
                </div>
                <div>
                    <label class="block font-medium mb-1">Listing Agent</label>
                    <select class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500">
                        <option>Select agent</option>
                        <option>John Smith</option>
                        <option>Jane Doe</option>
                    </select>
                </div>
            </div>
            <div class="grid grid-cols-1 md:grid-cols-3 gap-6 mb-4">
                <div>
                    <label class="block font-medium mb-1">Bedrooms</label>
                    <input type="number" placeholder="Number of bedrooms" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
                </div>
                <div>
                    <label class="block font-medium mb-1">Bathrooms</label>
                    <input type="number" placeholder="Number of bathrooms" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
                </div>
                <div>
                    <label class="block font-medium mb-1">Square Footage</label>
                    <input type="number" placeholder="Total square footage" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500" />
                </div>
            </div>
            <div class="mb-4">
                <label class="block font-medium mb-1">Description</label>
                <textarea placeholder="Enter property description" rows="3" class="w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-2 focus:ring-blue-500"></textarea>
            </div>
            <div class="mb-4">
                <label class="block font-medium mb-2">Features</label>
                <div class="grid grid-cols-2 md:grid-cols-3 gap-2">
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Garage</label>
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Swimming Pool</label>
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Garden</label>
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Air Conditioning</label>
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Fireplace</label>
                    <label class="flex items-center gap-2"><input type="checkbox" class="accent-blue-600">Security System</label>
                </div>
            </div>
            <div class="mb-6">
                <label class="block font-medium mb-2">Property Images</label>
                <div class="border-2 border-dashed border-gray-300 rounded-lg flex flex-col items-center justify-center py-8 text-gray-400 text-center cursor-pointer">
                    <svg class="w-10 h-10 mx-auto mb-2" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
                        <path d="M12 16v-8M8 12h8" />
                        <circle cx="12" cy="12" r="10" />
                    </svg>
                    <span>Click to upload images or drag and drop</span>
                    <span class="text-xs text-gray-400 mt-1">PNG, JPG, GIF up to 10MB</span>
                </div>
            </div>
            <div class="flex justify-between">
                <button type="button" class="bg-gray-500 hover:bg-gray-600 text-white px-6 py-2 rounded-md font-medium">Cancel</button>
                <button type="submit" class="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded-md font-medium">Add Property</button>
            </div>
        </form>
    </div>
    </body>


</body>
</html>
