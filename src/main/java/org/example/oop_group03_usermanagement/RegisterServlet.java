package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        String line = "Email address: "+email+", Password: "+password+", Username: "+username+"\n";

        String filePath = "D:/Tinara Y1S2/OOP/OOP_Project/OOP_Group03_UserManagement/users.txt";

        FileWriter fw = new FileWriter(filePath,true);

        System.out.println("Saving to file: "+filePath);

        fw.write(line);
        fw.close();

        response.sendRedirect("UserLogin.jsp");
    }

}
