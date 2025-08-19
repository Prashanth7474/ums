package com.ums.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "faculty_personal_details")
public class FacultyPersonalDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String fullname;

    @NotBlank
    private String phn_no;

    private String another_phn_no;

    @NotBlank
    private String dob;

    @NotBlank
    private String gender;

    @NotBlank
    private String fatherOrHusbandName;

    @NotBlank
    private String nationality;

    @NotBlank
    private String religion;

    @NotBlank
    private String caste;

    @NotBlank
    private String motherTongue;

    @NotNull
    private Boolean isPhysicallyChallenged;

    @NotBlank
    private String aadharNo;


    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getPhn_no() { return phn_no; }
    public void setPhn_no(String phn_no) { this.phn_no = phn_no; }

    public String getAnother_phn_no() { return another_phn_no; }
    public void setAnother_phn_no(String another_phn_no) { this.another_phn_no = another_phn_no; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getFatherOrHusbandName() { return fatherOrHusbandName; }
    public void setFatherOrHusbandName(String fatherOrHusbandName) { this.fatherOrHusbandName = fatherOrHusbandName; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }

    public String getCaste() { return caste; }
    public void setCaste(String caste) { this.caste = caste; }

    public String getMotherTongue() { return motherTongue; }
    public void setMotherTongue(String motherTongue) { this.motherTongue = motherTongue; }

    public Boolean getIsPhysicallyChallenged() { return isPhysicallyChallenged; }
    public void setIsPhysicallyChallenged(Boolean isPhysicallyChallenged) { this.isPhysicallyChallenged = isPhysicallyChallenged; }

    public String getAadharNo() { return aadharNo; }
    public void setAadharNo(String aadharNo) { this.aadharNo = aadharNo; }

 
} 