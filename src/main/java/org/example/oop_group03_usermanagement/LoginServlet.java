package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/login")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();

        System.out.println("LoginServlet started");
        System.out.println("Email entered: " +email);
        System.out.println("Attempting to read users...");

        UserManager fileHandler = new UserManager(getServletContext());
        ArrayList<User> users = fileHandler.ReadUsers();

        System.out.println("Loaded users: " + users.size());

        for(int i=0;i<users.size();i++)
        {
            User user = users.get(i);

            System.out.println("Checking user: " + user.getEmail()+"password: "+user.getPassword());
            System.out.println("Email entered: " + email+"password: "+password);

            if(user.getEmail().equals(email) && user.getPassword().equals(password))
            {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                response.sendRedirect("UserDashboard.jsp");
                return;
            }
        }

        response.sendRedirect("UserLogin.jsp?error=true");
    }

}
