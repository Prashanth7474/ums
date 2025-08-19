package com.ums.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "faculty_qualification")
public class FacultyQualification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String facultyId;

    @NotBlank
    private String qualification;

    @NotBlank
    private String branchOrSpecialization;

    @NotBlank
    private String level;

    @NotBlank
    private String institution;

    @NotBlank
    private String university;

    @NotBlank
    private String place;

    @NotBlank
    private String percentage;

    @NotBlank
    private String yop;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFacultyId() { return facultyId; }
    public void setFacultyId(String facultyId) { this.facultyId = facultyId; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getBranchOrSpecialization() { return branchOrSpecialization; }
    public void setBranchOrSpecialization(String branchOrSpecialization) { this.branchOrSpecialization = branchOrSpecialization; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }
    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }
    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }
    public String getPercentage() { return percentage; }
    public void setPercentage(String percentage) { this.percentage = percentage; }
    public String getYop() { return yop; }
    public void setYop(String yop) { this.yop = yop; }
} 