package com.example.profile_app.modal;

import jakarta.persistence.*;

@Entity
@Table(name = "technical_skill")
public class TechnicalSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skillName;
    private String proficiency;

    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public TechnicalSkill() {}

    public Long getId() { return id; }
    public String getSkillName() { return skillName; }
    public String getProficiency() { return proficiency; }
    public Profile getProfile() { return profile; }

    public void setId(Long id) { this.id = id; }
    public void setSkillName(String skillName) { this.skillName = skillName; }
    public void setProficiency(String proficiency) { this.proficiency = proficiency; }
    public void setProfile(Profile profile) { this.profile = profile; }
}