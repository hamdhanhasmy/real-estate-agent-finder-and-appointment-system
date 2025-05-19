package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletContext;

import java.io.*;
import java.util.ArrayList;

public class UserFileHandler {
    private final File file;

   public UserFileHandler(ServletContext servletContext)
   {
       String path = servletContext.getRealPath("/files/users.txt");
       file = new File(path);
   }

   public void saveUser(User user)throws IOException
   {
       FileWriter fw = new FileWriter(file,true);
       fw.write(user.printingText());
       fw.close();
   }

   public ArrayList<User> ReadUsers() throws IOException
   {
       ArrayList<User> users = new ArrayList<>();
       BufferedReader br = new BufferedReader(new FileReader(file));
       String line = br.readLine();

       while (line != null)
       {
           String[] data = line.split(", ");

           if(data.length == 3) {
               users.add(new User(data[0], data[1], data[2]));
           }
       }
       br.close();
       return users;
   }

   public void updateUser(String email,User updatedUser) throws IOException
   {
       ArrayList<User> users = ReadUsers();
       FileWriter fw = new FileWriter(file,false);

       for(int i=0; i<users.size(); i++)
       {
           User user = users.get(i);

           if(user.getEmail().equals(email))
           {
               fw.write(updatedUser.printingText());
           }
           else
           {
               fw.write(user.printingText());
           }
       }
       fw.close();
   }
}
