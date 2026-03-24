package com.example.profile_app.Modal;

import jakarta.persistence.*;

@Entity
@Table(name = "research_paper")
public class ResearchPaper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String link;
    private String description;

    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public ResearchPaper() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLink() { return link; }
    public String getDescription() { return description; }
    public Profile getProfile() { return profile; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setLink(String link) { this.link = link; }
    public void setDescription(String description) { this.description = description; }
    public void setProfile(Profile profile) { this.profile = profile; }
}