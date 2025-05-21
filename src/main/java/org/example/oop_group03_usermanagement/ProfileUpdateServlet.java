package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/updateProfile")
public class ProfileUpdateServlet extends HttpServlet{

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null)
        {
            resp.sendRedirect("UserLogin.jsp");
            return;
        }

        String newUsername = req.getParameter("username");
        String newPassword = req.getParameter("password");

        User updatedUser = new User(currentUser.getUserId(), currentUser.getEmail(), newPassword, newUsername);
        UserManager fileHandler = new UserManager(getServletContext());

        fileHandler.updateUser(currentUser.getEmail(), updatedUser);

        session.setAttribute("user", updatedUser);

        resp.sendRedirect("UserLogin.jsp?updated=true");
    }
}
