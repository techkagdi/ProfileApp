package com.example.profile_app.modal;


import jakarta.persistence.*;

@Entity
@Table(name = "education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String degree;
    private String field;
    private String institution;
    private int startYear;
    private int endYear;
    private String grade;

    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public Education() {}

    public Long getId() { return id; }
    public String getDegree() { return degree; }
    public String getField() { return field; }
    public String getInstitution() { return institution; }
    public int getStartYear() { return startYear; }
    public int getEndYear() { return endYear; }
    public String getGrade() { return grade; }
    public Profile getProfile() { return profile; }

    public void setId(Long id) { this.id = id; }
    public void setDegree(String degree) { this.degree = degree; }
    public void setField(String field) { this.field = field; }
    public void setInstitution(String institution) { this.institution = institution; }
    public void setStartYear(int startYear) { this.startYear = startYear; }
    public void setEndYear(int endYear) { this.endYear = endYear; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setProfile(Profile profile) { this.profile = profile; }
}