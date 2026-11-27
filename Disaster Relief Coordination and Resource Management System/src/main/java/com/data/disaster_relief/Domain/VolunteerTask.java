package com.data.disaster_relief.Domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class VolunteerTask {
    private Integer id;

    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters")
    private String description;

    @NotBlank(message = "Volunteer name is required")
    @Size(max = 100, message = "Volunteer name cannot exceed 100 characters")
    private String volunteerName;

    @NotBlank(message = "Volunteer contact is required")
    @Size(max = 50, message = "Volunteer contact cannot exceed 50 characters")
    private String volunteerContact;

    private LocalDate dueDate;

    private String status;

    public VolunteerTask() { }

    public VolunteerTask(Integer id, String title, String description, String volunteerName,
                          String volunteerContact, LocalDate dueDate, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.volunteerName = volunteerName;
        this.volunteerContact = volunteerContact;
        this.dueDate = dueDate;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getVolunteerName() { return volunteerName; }
    public void setVolunteerName(String volunteerName) { this.volunteerName = volunteerName; }
    public String getVolunteerContact() { return volunteerContact; }
    public void setVolunteerContact(String volunteerContact) { this.volunteerContact = volunteerContact; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
