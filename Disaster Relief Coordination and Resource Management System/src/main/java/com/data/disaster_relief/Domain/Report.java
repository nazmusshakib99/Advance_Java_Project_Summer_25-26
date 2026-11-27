package com.data.disaster_relief.Domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class Report {
    private Integer id;

    @NotBlank(message = "Report title is required")
    @Size(max = 150, message = "Report title cannot exceed 150 characters")
    private String title;

    @NotBlank(message = "Report type is required")
    @Size(max = 100, message = "Report type cannot exceed 100 characters")
    private String type;

    private String generatedBy;
    private String summary;
    private LocalDateTime generatedAt;

    public Report() { }

    public Report(Integer id, String title, String type, String generatedBy, String summary, LocalDateTime generatedAt) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.generatedBy = generatedBy;
        this.summary = summary;
        this.generatedAt = generatedAt;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getGeneratedBy() { return generatedBy; }
    public void setGeneratedBy(String generatedBy) { this.generatedBy = generatedBy; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }
}
