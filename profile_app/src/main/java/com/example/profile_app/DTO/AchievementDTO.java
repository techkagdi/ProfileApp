package com.example.profile_app.DTO;

public class AchievementDTO {
 
    private Long id;
    private String title;
    private String description;
 
    public AchievementDTO() {}
 
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
 
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
}
 