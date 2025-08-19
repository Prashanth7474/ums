package com.ums.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "department")
public class DepartmentDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer department_id;

    @NotBlank(message = "Department name is mandatory")
    private String department_name;

    @NotBlank(message = "Department code is mandatory")
    private String department_code;

    @Lob
    private String description;

    private Integer established_year;

    @OneToOne
    @JoinColumn(name = "head_of_department_user_id", referencedColumnName = "id")
    private HODRegistrationRequestDTO headOfDepartment;

    private Integer faculty_count;

    // Getters and Setters
    public Integer getDepartment_id() { return department_id; }
    public void setDepartment_id(Integer department_id) { this.department_id = department_id; }

    public String getDepartment_name() { return department_name; }
    public void setDepartment_name(String department_name) { this.department_name = department_name; }

    public String getDepartment_code() { return department_code; }
    public void setDepartment_code(String department_code) { this.department_code = department_code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getEstablished_year() { return established_year; }
    public void setEstablished_year(Integer established_year) { this.established_year = established_year; }

    public HODRegistrationRequestDTO getHeadOfDepartment() { return headOfDepartment; }
    public void setHeadOfDepartment(HODRegistrationRequestDTO headOfDepartment) { this.headOfDepartment = headOfDepartment; }

    public Integer getFaculty_count() { return faculty_count; }
    public void setFaculty_count(Integer faculty_count) { this.faculty_count = faculty_count; }
} 