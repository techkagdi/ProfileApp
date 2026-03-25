package com.example.profile_app.DTO;

public class WorkExperienceDTO {
 
    private Long id;
    private String company;
    private String role;
    private String description;
    private int startYear;
    private int endYear;
 
    public WorkExperienceDTO() {}
 
    public Long getId() { return id; }
    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getDescription() { return description; }
    public int getStartYear() { return startYear; }
    public int getEndYear() { return endYear; }
 
    public void setId(Long id) { this.id = id; }
    public void setCompany(String company) { this.company = company; }
    public void setRole(String role) { this.role = role; }
    public void setDescription(String description) { this.description = description; }
    public void setStartYear(int startYear) { this.startYear = startYear; }
    public void setEndYear(int endYear) { this.endYear = endYear; }
}
 
