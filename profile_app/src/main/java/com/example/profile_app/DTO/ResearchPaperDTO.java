package com.example.profile_app.DTO;
public class ResearchPaperDTO {
 
    private Long id;
    private String title;
    private String link;
    private String description;
 
    public ResearchPaperDTO() {}
 
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLink() { return link; }
    public String getDescription() { return description; }
 
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setLink(String link) { this.link = link; }
    public void setDescription(String description) { this.description = description; }
}
 