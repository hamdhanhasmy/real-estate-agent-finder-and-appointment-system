package org.example.oop_group03_usermanagement;

import jakarta.servlet.ServletContext;

import java.io.*;
import java.util.ArrayList;

public class UserManager {
    private final File file;

   public UserManager(ServletContext servletContext)
   {
       String path = servletContext.getRealPath("/WEB-INF/data/users.txt");
       this.file = new File(path);

       if(!file.exists())
       {
           try
           {
               file.getParentFile().mkdirs();
               file.createNewFile();
               System.out.println("User file created at: " + file.getAbsolutePath());
           } catch (IOException e) {
               e.printStackTrace();
           }
       }
   }

   public void saveUser(User user)throws IOException
   {
       FileWriter fw = new FileWriter(file,true);
       fw.write(user.printingText().trim()+"\n");
       fw.close();
   }

   public ArrayList<User> ReadUsers() throws IOException
   {
       ArrayList<User> users = new ArrayList<>();
       BufferedReader br = new BufferedReader(new FileReader(file));
       String line;

       while ((line=br.readLine()) != null)
       {
           String[] data = line.trim().split(",\\s*");

           if(data.length == 4) {
               users.add(new User(data[0].trim(), data[3].trim(), data[2].trim(), data[1].trim()));
           }
       }
       br.close();
       return users;
   }

   public void updateUser(String email,User updatedUser) throws IOException
   {
       ArrayList<User> users = ReadUsers();
       System.out.println("Inside readUsers: ");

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

   public String generateUserId() throws IOException
   {
       ArrayList<User> users = ReadUsers();
       int maxId = 1000;

       for(int i=0; i<users.size(); i++)
       {
           User user = users.get(i);

           try{
               String idNum = user.getUserId().substring(1);
               int id = Integer.parseInt(idNum);

               if(id > maxId)
               {
                   maxId = id;
               }

           }
           catch(Exception e){

           }
       }
       return "U" +(maxId+1);
   }

   public boolean emailExists(String email) throws IOException
   {
       ArrayList<User> users = ReadUsers();

       for(int i=0; i<users.size(); i++)
       {
           User user = users.get(i);

           if(user.getEmail().equals(email.trim()))
           {
               return true;
           }
       }
       return false;
   }

   public void overriteUsers(ArrayList<User> users) throws IOException
   {
       FileWriter fw = new FileWriter(file,false);
       for(int i=0; i<users.size(); i++)
       {
           User user = users.get(i);
           fw.write(user.printingText().trim()+"\n");
       }
       fw.close();
   }

}
