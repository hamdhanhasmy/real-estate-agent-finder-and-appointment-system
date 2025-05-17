package org.example.oop_group03_usermanagement;

public class User {
    private String email;
    private String password;
    private String Username;

    public User(String email, String password, String username) {
        this.email = email;
        this.password = password;
        Username = username;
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
}
