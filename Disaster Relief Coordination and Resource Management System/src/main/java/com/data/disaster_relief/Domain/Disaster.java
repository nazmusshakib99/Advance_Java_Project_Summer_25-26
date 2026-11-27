package com.data.disaster_relief.Domain;

public class Disaster {
    private Integer id;
    private String name;
    private String category;
    private String description;
    private String affectedArea;
    private String status;

    public Disaster() { }
    public Disaster(Integer id, String name, String category, String description, String affectedArea, String status) {
        this.id = id; this.name = name; this.category = category; this.description = description;
        this.affectedArea = affectedArea; this.status = status;
    }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAffectedArea() { return affectedArea; }
    public void setAffectedArea(String affectedArea) { this.affectedArea = affectedArea; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
