package com.example.profile_app.DTO;

public class UserResponseDTO {
 
    private Long id;
    private String email;
    private String slug;
    private String fullName;
 
    public UserResponseDTO() {}
 
    public UserResponseDTO(Long id, String email, String slug, String fullName) {
        this.id = id;
        this.email = email;
        this.slug = slug;
        this.fullName = fullName;
    }
 
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getSlug() { return slug; }
    public String getFullName() { return fullName; }
 
    public void setId(Long id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setSlug(String slug) { this.slug = slug; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
 