package com.ums.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "event")
public class EventRequestDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @NotNull(message = "Start DateTime is required")
    private LocalDateTime startDateTime;

    @NotNull(message = "End DateTime is required")
    private LocalDateTime endDateTime;

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Target Years is required")
    private String targetYears;

    @NotBlank(message = "Target Sections is required")
    private String targetSections;

    @NotBlank(message = "Target Audience is required")
    private String targetAudience;

    @NotBlank(message = "Created By is required")
    private String createdBy;

    @NotBlank(message = "Created By Role is required")
    private String createdByRole;

    private String attachment;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

 
    @Column(name = "department_id", nullable = true)
    private Integer departmentId;


	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getStartDateTime() {
		return startDateTime;
	}

	public void setStartDateTime(LocalDateTime startDateTime) {
		this.startDateTime = startDateTime;
	}

	public LocalDateTime getEndDateTime() {
		return endDateTime;
	}

	public void setEndDateTime(LocalDateTime endDateTime) {
		this.endDateTime = endDateTime;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getTargetYears() {
		return targetYears;
	}

	public void setTargetYears(String targetYears) {
		this.targetYears = targetYears;
	}

	public String getTargetSections() {
		return targetSections;
	}

	public void setTargetSections(String targetSections) {
		this.targetSections = targetSections;
	}

	public String getTargetAudience() {
		return targetAudience;
	}

	public void setTargetAudience(String targetAudience) {
		this.targetAudience = targetAudience;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedByRole() {
		return createdByRole;
	}

	public void setCreatedByRole(String createdByRole) {
		this.createdByRole = createdByRole;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}

	 

    
    
    // Getters and Setters (if you're not using Lombok)
}
