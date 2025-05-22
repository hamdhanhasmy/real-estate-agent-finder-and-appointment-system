package org.example.oop_group03_usermanagement;

public class User {
    private String userId;
    private String email;
    private String password;
    private String Username;

    public User(String userId, String email, String password, String Username) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.Username = Username;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String printingText()
    {
        return userId+", "+email+", "+password+", "+Username+"\n";
    }
}
