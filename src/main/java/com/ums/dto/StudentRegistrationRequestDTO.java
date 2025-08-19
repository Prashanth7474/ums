package com.ums.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "student")
public class StudentRegistrationRequestDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String htNo;

    @NotBlank
    private String adminNo;

    @NotBlank
    private String rollNo;

    @NotBlank
    private String name;

    @NotBlank
    private String program;

    @NotBlank
    private String branch;

    @NotBlank
    private String sem;

    @NotBlank
    @Column(unique = true)
    private String email;

    @NotBlank
    private String password;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHtNo() { return htNo; }
    public void setHtNo(String htNo) { this.htNo = htNo; }

    public String getAdminNo() { return adminNo; }
    public void setAdminNo(String adminNo) { this.adminNo = adminNo; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getSem() { return sem; }
    public void setSem(String sem) { this.sem = sem; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}