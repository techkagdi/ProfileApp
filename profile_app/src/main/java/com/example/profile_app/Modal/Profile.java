package com.example.profile_app.modal;



import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "profile")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String bio;
    private String location;

    @Column(unique = true)
    private String slug;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<Education> educationList;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<WorkExperience> workList;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<TechnicalSkill> skills;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<Achievement> achievements;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<ResearchPaper> researchPapers;

    public Profile() {}

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getSlug() { return slug; }
    public User getUser() { return user; }

    public List<Education> getEducationList() { return educationList; }
    public List<WorkExperience> getWorkList() { return workList; }
    public List<TechnicalSkill> getSkills() { return skills; }
    public List<Achievement> getAchievements() { return achievements; }
    public List<ResearchPaper> getResearchPapers() { return researchPapers; }

    public void setId(Long id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setBio(String bio) { this.bio = bio; }
    public void setLocation(String location) { this.location = location; }
    public void setSlug(String slug) { this.slug = slug; }
    public void setUser(User user) { this.user = user; }

    public void setEducationList(List<Education> educationList) { this.educationList = educationList; }
    public void setWorkList(List<WorkExperience> workList) { this.workList = workList; }
    public void setSkills(List<TechnicalSkill> skills) { this.skills = skills; }
    public void setAchievements(List<Achievement> achievements) { this.achievements = achievements; }
    public void setResearchPapers(List<ResearchPaper> researchPapers) { this.researchPapers = researchPapers; }
}