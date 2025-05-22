package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        ServletContext context = getServletContext();
        UserManager u1 = new UserManager(context);
        String userId = u1.generateUserId();


        if(u1.emailExists(email))
        {
            response.sendRedirect("UserRegister.jsp?error=email_exists");
            return;
        }

        User newUser = new User(userId, username, password, email);
        UserManager userManager = new UserManager(getServletContext());

        userManager.saveUser(newUser);

        response.sendRedirect("UserLogin.jsp");
    }

}
