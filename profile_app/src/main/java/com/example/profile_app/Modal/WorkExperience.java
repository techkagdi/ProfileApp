package com.example.profile_app.modal;


import jakarta.persistence.*;

@Entity
@Table(name = "work_experience")
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String role;
    private String description;
    private int startYear;
    private int endYear;

    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public WorkExperience() {}

    public Long getId() { return id; }
    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getDescription() { return description; }
    public int getStartYear() { return startYear; }
    public int getEndYear() { return endYear; }
    public Profile getProfile() { return profile; }

    public void setId(Long id) { this.id = id; }
    public void setCompany(String company) { this.company = company; }
    public void setRole(String role) { this.role = role; }
    public void setDescription(String description) { this.description = description; }
    public void setStartYear(int startYear) { this.startYear = startYear; }
    public void setEndYear(int endYear) { this.endYear = endYear; }
    public void setProfile(Profile profile) { this.profile = profile; }
}