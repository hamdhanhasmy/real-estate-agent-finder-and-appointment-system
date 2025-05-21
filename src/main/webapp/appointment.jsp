<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.appointment_management.AppointmentManagement" %>
<%@ page import="com.example.appointment_management.model.Appointment" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Real Estate Agent Finder - Appointment Management</title>
    <style>
        /* Basic styling for header, navigation, and content */
        body {
            margin: 0;
            font-family: Arial, sans-serif;
        }
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 15px 20px;
            text-align: center;
        }
        .header h1 {
            margin: 0;
            font-size: 24px;
        }
        .nav-panel {
            background-color: #34495e;
            padding: 10px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .nav-panel a {
            color: white;
            text-decoration: none;
            padding: 10px 15px;
            font-size: 16px;
        }
        .nav-panel a:hover {
            background-color: #1abc9c;
            border-radius: 5px;
        }
        .nav-left {
            display: flex;
            gap: 10px;
        }
        .nav-right {
            display: flex;
            gap: 10px;
        }
        .content {
            padding: 20px;
        }
        .topic {
            font-size: 28px;
            font-weight: bold;
            margin-bottom: 20px;
        }
        .new-appointment {
            float: right;
            background-color: #1abc9c;
            color: white;
            padding: 10px 15px;
            text-decoration: none;
            border-radius: 5px;
            font-size: 16px;
        }
        .new-appointment:hover {
            background-color: #16a085;
        }
        /* Tabbed Interface */
        .tab-container {
            margin-top: 20px;
        }
        .tab-buttons {
            display: flex;
            border-bottom: 2px solid #ccc;
        }
        .tab-button {
            padding: 10px 20px;
            background-color: #f1f1f1;
            border: none;
            cursor: pointer;
            font-size: 16px;
        }
        .tab-button.active {
            background-color: #34495e;
            color: white;
        }
        .tab-content {
            display: none;
            padding: 20px;
            border: 1px solid #ccc;
            border-top: none;
        }
        .tab-content.active {
            display: block;
        }
        /* Calendar View */
        .calendar {
            width: 100%;
            border-collapse: collapse;
        }
        .calendar th, .calendar td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: center;
            width: 14.28%; /* 7 days in a week */
        }
        .calendar th {
            background-color: #34495e;
            color: white;
        }
        .calendar td {
            height: 80px;
            vertical-align: top;
        }
        .calendar .appointment {
            background-color: #1abc9c;
            color: white;
            padding: 2px 5px;
            border-radius: 3px;
            font-size: 12px;
            margin-top: 5px;
            display: inline-block;
        }
        /* List View */
        .list-table {
            width: 100%;
            border-collapse: collapse;
        }
        .list-table th, .list-table td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: left;
        }
        .list-table th {
            background-color: #34495e;
            color: white;
        }
        .list-table tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        /* Edit and Delete Button Styling */
        .edit-button, .delete-button {
            padding: 5px 10px;
            text-decoration: none;
            border-radius: 3px;
            font-size: 14px;
        }
        .edit-button {
            background-color: #1abc9c;
            color: white;
        }
        .edit-button:hover {
            background-color: #16a085;
        }
        .delete-button {
            background-color: #e74c3c;
            color: white;
        }
        .delete-button:hover {
            background-color: #c0392b;
        }
        /* Message Styling */
        .message {
            color: #2ecc71;
            font-weight: bold;
            margin-bottom: 15px;
        }
        .error {
            color: #e74c3c;
        }
    </style>
</head>
<body>
<!-- Header with Website Name -->
<div class="header">
    <h1>RealEstateFinder</h1>
</div>

<!-- Navigation Panel -->
<div class="nav-panel">
    <div class="nav-left">
        <a href="index.jsp">Dashboard</a>
        <a href="#properties">Properties</a>
        <a href="appointment.jsp">Appointments</a>
        <a href="#users">Users</a>
    </div>
    <div class="nav-right">
        <a href="#agent-portal">Agent Portal</a>
    </div>
</div>

<!-- Main Content -->
<div class="content">
    <!-- Topic Heading -->
    <div class="topic">Appointment Management</div>

    <!-- New Appointment Button -->
    <a href="bookAppointment.jsp" class="new-appointment">New Appointment</a>

    <!-- Display Message -->
    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
            String messageClass = message.contains("successfully") ? "message" : "message error";
    %>
    <div class="<%= messageClass %>"><%= message %></div>
    <%
        }
    %>

    <!-- Tabbed Interface -->
    <div class="tab-container">
        <!-- Tab Buttons -->
        <div class="tab-buttons">
            <button class="tab-button active" onclick="openTab('calendarView')">Calendar View</button>
            <button class="tab-button" onclick="openTab('listView')">List View</button>
        </div>

        <!-- Fetch Appointments -->
        <%
            AppointmentManagement appointmentManagement = new AppointmentManagement();
            List<Appointment> appointments = appointmentManagement.readAppointments();
        %>

        <!-- Calendar View Tab -->
        <div id="calendarView" class="tab-content active">
            <h3>Calendar View - May 2025</h3>
            <table class="calendar">
                <thead>
                <tr>
                    <th>Sun</th>
                    <th>Mon</th>
                    <th>Tue</th>
                    <th>Wed</th>
                    <th>Thu</th>
                    <th>Fri</th>
                    <th>Sat</th>
                </tr>
                </thead>
                <tbody>
                <!-- Week 1: May starts on a Thursday (May 1, 2025) -->
                <tr>
                    <td></td>
                    <td></td>
                    <td></td>
                    <td></td>
                    <td>1</td>
                    <td>2</td>
                    <td>3</td>
                </tr>
                <!-- Week 2 -->
                <tr>
                    <td>4</td>
                    <td>5</td>
                    <td>6</td>
                    <td>7</td>
                    <td>8</td>
                    <td>9</td>
                    <td>10</td>
                </tr>
                <!-- Week 3 -->
                <tr>
                    <td>11</td>
                    <td>12</td>
                    <td>13</td>
                    <td>14</td>
                    <td>15</td>
                    <td>16</td>
                    <td>17</td>
                </tr>
                <!-- Week 4 -->
                <tr>
                    <td>18</td>
                    <td>19</td>
                    <td>20
                        <%
                            for (Appointment appointment : appointments) {
                                if (appointment.getDate().getYear() == 2025 &&
                                        appointment.getDate().getMonthValue() == 5 &&
                                        appointment.getDate().getDayOfMonth() == 20) {
                        %>
                        <div class="appointment"><%= appointment.getTime() %> - Agent <%= appointment.getAgentId() %></div>
                        <%
                                }
                            }
                        %>
                    </td>
                    <td>21</td>
                    <td>22</td>
                    <td>23</td>
                    <td>24</td>
                </tr>
                <!-- Week 5 -->
                <tr>
                    <td>25</td>
                    <td>26</td>
                    <td>27</td>
                    <td>28</td>
                    <td>29</td>
                    <td>30</td>
                    <td>31</td>
                </tr>
                </tbody>
            </table>
        </div>

        <!-- List View Tab -->
        <div id="listView" class="tab-content">
            <h3>List View</h3>
            <table class="list-table">
                <thead>
                <tr>
                    <th>Appointment ID</th>
                    <th>Agent ID</th>
                    <th>Date</th>
                    <th>Time</th>
                    <th>Edit</th>
                    <th>Delete</th>
                </tr>
                </thead>
                <tbody>
                <%
                    for (Appointment appointment : appointments) {
                %>
                <tr>
                    <td><%= appointment.getAppointmentId() %></td>
                    <td><%= appointment.getAgentId() %></td>
                    <td><%= appointment.getDate() %></td>
                    <td><%= appointment.getTime() %></td>
                    <td><a href="editAppointment.jsp?appointmentId=<%= appointment.getAppointmentId() %>" class="edit-button">Edit</a></td>
                    <td><a href="DeleteAppointmentServlet?appointmentId=<%= appointment.getAppointmentId() %>" class="delete-button" onclick="return confirm('Are you sure you want to delete this appointment?')">Delete</a></td>
                </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Simple JavaScript for Tab Switching -->
<script>
    function openTab(tabName) {
        // Hide all tab contents
        var tabs = document.getElementsByClassName("tab-content");
        for (var i = 0; i < tabs.length; i++) {
            tabs[i].classList.remove("active");
        }

        // Remove active class from all tab buttons
        var buttons = document.getElementsByClassName("tab-button");
        for (var i = 0; i < buttons.length; i++) {
            buttons[i].classList.remove("active");
        }

        // Show the selected tab and mark its button as active
        document.getElementById(tabName).classList.add("active");
        event.currentTarget.classList.add("active");
    }
</script>
</body>
</html>