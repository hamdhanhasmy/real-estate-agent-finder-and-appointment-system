package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/deleteAccount")
public class DeleteAccountServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        HttpSession session = request.getSession();
        User currentUser = (User)session.getAttribute("user");

        if(currentUser == null)
        {
            System.out.println("No user in session");
            response.sendRedirect("UserLogin.jsp");
            return;
        }

        System.out.println("Trying to delete: " + currentUser.getEmail());

        UserManager userManager = new UserManager(getServletContext());

        ArrayList<User> users = userManager.ReadUsers();

        System.out.println("Total users before: " + users.size());

        ArrayList<User> updateUsers = new ArrayList<>();

        for(int i=0; i<users.size(); i++)
        {
            User u = users.get(i);
            if(!u.getEmail().equals(currentUser.getEmail()))
            {
                updateUsers.add(u);
            }
        }

        System.out.println("Total users after: " + updateUsers.size());

        userManager.overriteUsers(updateUsers);

        session.invalidate();
        response.sendRedirect("UserRegister.jsp? deleted=true");
        System.out.println("Directed to user register page");
    }

}
