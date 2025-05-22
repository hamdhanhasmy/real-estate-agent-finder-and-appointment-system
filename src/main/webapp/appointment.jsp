<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.example.model.Appointment" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>RealEstateFinder - Appointments</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #2c3e50;
            color: white;
            padding: 1em;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .website-name {
            font-size: 1.5em;
            font-weight: bold;
        }
        nav {
            display: flex;
            gap: 20px;
        }
        nav a {
            color: white;
            text-decoration: none;
            font-size: 1em;
        }
        nav a:hover {
            text-decoration: underline;
        }
        .agent-portal {
            background-color: #3498db;
            padding: 0.5em 1em;
            border-radius: 5px;
        }
        .agent-portal:hover {
            background-color: #2980b9;
        }
        .container {
            padding: 20px;
        }
        .new-appointment-btn {
            background-color: #2ecc71;
            color: white;
            border: none;
            padding: 0.5em 1em;
            border-radius: 5px;
            cursor: pointer;
        }
        .new-appointment-btn:hover {
            background-color: #27ae60;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #34495e;
            color: white;
        }
        td button {
            color: white;
            border: none;
            padding: 0.3em 0.7em;
            border-radius: 5px;
            cursor: pointer;
        }
        td button.edit {
            background-color: #2ecc71;
        }
        td button.edit:hover {
            background-color: #27ae60;
        }
        td button.delete {
            background-color: #e74c3c;
        }
        td button.delete:hover {
            background-color: #c0392b;
        }
        .form-container {
            display: none;
            background-color: #f5f5f5;
            padding: 20px;
            border-radius: 5px;
            margin: 20px auto;
            width: 300px;
            position: fixed;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
        }
        .form-container.active {
            display: block;
        }
        .form-container h2 {
            margin-top: 0;
        }
        .form-container label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .form-container input {
            width: 100%;
            padding: 8px;
            margin-bottom: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .form-container button {
            background-color: #2ecc71;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
        }
        .form-container button:hover {
            background-color: #27ae60;
        }
        .message {
            color: #2ecc71;
            margin-top: 10px;
        }
        .error {
            color: #e74c3c;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<header>
    <div class="website-name">RealEstateFinder</div>
    <nav>
        <a href="index.jsp">Dashboard</a>
        <a href="#properties">Properties</a>
        <a href="appointment.jsp">Appointments</a>
        <a href="#users">Users</a>
        <a href="#agent-portal" class="agent-portal">Agent Portal</a>
    </nav>
</header>
<div class="container">
    <h2>Appointment Management</h2>
    <button class="new-appointment-btn" onclick="showNewForm()">New Appointment</button>
    <%
        String message = request.getParameter("message");
        if (message != null) {
            if (message.contains("Error")) {
                out.println("<p class='error'>" + message + "</p>");
            } else {
                out.println("<p class='message'>" + message + "</p>");
            }
        }
    %>
    <div>
        <h3>List View</h3>
        <table>
            <tr>
                <th>Appointment ID</th>
                <th>Agent ID</th>
                <th>Date</th>
                <th>Time</th>
                <th>Edit</th>
                <th>Delete</th>
            </tr>
            <%
                try {
                    List<Appointment> appointments = Appointment.getAllAppointments(application);
                    for (Appointment appointment : appointments) {
                        String appointmentId = appointment.getAppointmentId();
                        String agentId = appointment.getAgentId();
                        String date = appointment.getDate();
                        String time = appointment.getTime();
            %>
            <tr>
                <td><%= appointmentId %></td>
                <td><%= agentId %></td>
                <td><%= date %></td>
                <td><%= time %></td>
                <td><button class="edit" onclick="showEditForm('<%= appointmentId %>', '<%= agentId %>', '<%= date %>', '<%= time %>')">Edit</button></td>
                <td><button class="delete" onclick="window.location.href='deleteAppointment?appointmentId=<%= appointmentId %>'">Delete</button></td>
            </tr>
            <%
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='6' class='error'>Error loading appointments: " + e.getMessage() + "</td></tr>");
                }
            %>
        </table>
    </div>
    <div id="newForm" class="form-container">
        <h2>Book a New Appointment</h2>
        <form action="newAppointment" method="post">
            <label>User ID</label>
            <input type="text" name="userId" id="newUserId">
            <label>Agent ID</label>
            <input type="text" name="agentId" id="newAgentId">
            <label>Date</label>
            <input type="date" name="date" id="newDate">
            <label>Time</label>
            <input type="time" name="time" id="newTime">
            <button type="submit">Book Appointment</button>
        </form>
    </div>
    <div id="editForm" class="form-container">
        <h2>Edit Appointment</h2>
        <form action="editAppointment" method="post">
            <input type="hidden" name="appointmentId" id="editAppointmentId">
            <label>Agent ID</label>
            <input type="text" name="agentId" id="editAgentId">
            <label>Date</label>
            <input type="date" name="date" id="editDate">
            <label>Time</label>
            <input type="time" name="time" id="editTime">
            <button type="submit">Save Changes</button>
        </form>
    </div>
</div>

<script>
    function showNewForm() {
        document.getElementById('newForm').classList.add('active');
        document.getElementById('editForm').classList.remove('active');
    }

    function showEditForm(appointmentId, agentId, date, time) {
        document.getElementById('editForm').classList.add('active');
        document.getElementById('newForm').classList.remove('active');
        document.getElementById('editAppointmentId').value = appointmentId;
        document.getElementById('editAgentId').value = agentId;
        document.getElementById('editDate').value = date.replace(/(\d{4})-(\d{2})-(\d{2})/, '$3/$2/$1');
        document.getElementById('editTime').value = time.replace(/ (\w+)/, '');
    }
</script>
</body>
</html>