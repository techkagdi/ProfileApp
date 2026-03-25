package com.example.profile_app.DTO;


public class ProfileRequestDTO {
 
    private String fullName;
    private String bio;
    private String location;
    private String slug;
 
    public ProfileRequestDTO() {}
 
    public String getFullName() { return fullName; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getSlug() { return slug; }
 
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setBio(String bio) { this.bio = bio; }
    public void setLocation(String location) { this.location = location; }
    public void setSlug(String slug) { this.slug = slug; }
}
 