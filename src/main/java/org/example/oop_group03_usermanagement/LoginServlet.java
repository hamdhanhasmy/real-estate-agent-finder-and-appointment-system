package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

@WebServlet("/login")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        BufferedReader br = new BufferedReader(new FileReader(getServletContext().getRealPath("D:/Tinara Y1S2/OOP/OOP_Project/OOP_Group03_UserManagement/users.txt")));

        String line;
        boolean found = false;
        String name = "";

        while ((line = br.readLine()) != null)
        {
            String[] parts = line.split(", ");

            if (parts[0].equals(email) && parts[1].equals(password))
            {
                found = true;
                name = parts[2];
                break;
            }
        }
        br.close();

        if(found)
        {
            HttpSession session = request.getSession();
            session.setAttribute("email", email);
            session.setAttribute("name", name);
            response.sendRedirect("UserProfileUpdate.jsp");
        }
        else
        {
            response.sendRedirect("UserLogin.jsp? error=true");
        }
    }

}
