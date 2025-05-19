package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileInputStream;
import java.io.IOException;

@WebServlet("/backup")
public class BackupServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        FileBackupManager backupManager = new FileBackupManager();
        backupManager.backupFile(getServletContext());

        response.getWriter().println("Backup complete.");
    }
}
