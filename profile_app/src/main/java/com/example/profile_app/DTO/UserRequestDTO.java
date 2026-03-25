package com.example.profile_app.DTO;

public class UserRequestDTO {
 
    private String email;
    private String password;
 
    public UserRequestDTO() {}
 
    public String getEmail() { return email; }
    public String getPassword() { return password; }
 
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}
 