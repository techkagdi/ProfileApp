package com.example.profile_app.DTO;


import java.util.List;
 
public class ProfileResponseDTO {
 
    private Long id;
    private String fullName;
    private String bio;
    private String location;
    private String slug;
    private String email;
 
    private List<EducationDTO> educationList;
    private List<WorkExperienceDTO> workList;
    private List<TechnicalSkillDTO> skills;
    private List<AchievementDTO> achievements;
    private List<ResearchPaperDTO> researchPapers;
 
    public ProfileResponseDTO() {}
 
    // ─── Getters ──────────────────────────────────────────────────────────────
 
    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getSlug() { return slug; }
    public String getEmail() { return email; }
    public List<EducationDTO> getEducationList() { return educationList; }
    public List<WorkExperienceDTO> getWorkList() { return workList; }
    public List<TechnicalSkillDTO> getSkills() { return skills; }
    public List<AchievementDTO> getAchievements() { return achievements; }
    public List<ResearchPaperDTO> getResearchPapers() { return researchPapers; }
 
    // ─── Setters ──────────────────────────────────────────────────────────────
 
    public void setId(Long id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setBio(String bio) { this.bio = bio; }
    public void setLocation(String location) { this.location = location; }
    public void setSlug(String slug) { this.slug = slug; }
    public void setEmail(String email) { this.email = email; }
    public void setEducationList(List<EducationDTO> educationList) { this.educationList = educationList; }
    public void setWorkList(List<WorkExperienceDTO> workList) { this.workList = workList; }
    public void setSkills(List<TechnicalSkillDTO> skills) { this.skills = skills; }
    public void setAchievements(List<AchievementDTO> achievements) { this.achievements = achievements; }
    public void setResearchPapers(List<ResearchPaperDTO> researchPapers) { this.researchPapers = researchPapers; }
}