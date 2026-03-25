package com.example.profile_app.DTO;

public class TechnicalSkillDTO {
 
    private Long id;
    private String skillName;
    private String proficiency;
 
    public TechnicalSkillDTO() {}
 
    public Long getId() { return id; }
    public String getSkillName() { return skillName; }
    public String getProficiency() { return proficiency; }
 
    public void setId(Long id) { this.id = id; }
    public void setSkillName(String skillName) { this.skillName = skillName; }
    public void setProficiency(String proficiency) { this.proficiency = proficiency; }
}