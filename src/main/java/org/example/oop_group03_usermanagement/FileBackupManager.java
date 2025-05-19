package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletContext;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileBackupManager {

    public void backupFile(ServletContext servletContext) throws IOException
    {
        String sourcePath = servletContext.getRealPath("/files/users.txt");
        String destinationPath = "src/main/webapp/files/users.txt";

        File source = new File(sourcePath);
        File destination = new File(destinationPath);

        FileInputStream fis = new FileInputStream(source);
        FileOutputStream fos = new FileOutputStream(destination);

        byte[] buffer = new byte[1024];
        int length = fis.read(buffer);

        while (length > 0)
        {
            fos.write(buffer,0,length);
        }

        fis.close();
        fos.close();

        System.out.println("Backup complete.");
    }
}
