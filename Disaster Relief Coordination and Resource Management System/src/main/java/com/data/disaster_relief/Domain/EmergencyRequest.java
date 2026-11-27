package com.data.disaster_relief.Domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EmergencyRequest {
    private Integer id;

    @NotNull(message = "Citizen id is required")
    private Integer citizenId;

    @NotNull(message = "Disaster id is required")
    private Integer disasterId;

    @NotBlank(message = "Emergency type is required")
    @Size(max = 100, message = "Emergency type cannot exceed 100 characters")
    private String emergencyType;

    @NotBlank(message = "Location is required")
    @Size(max = 255, message = "Location cannot exceed 255 characters")
    private String location;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters")
    private String description;

    private String status;

    public EmergencyRequest() { }

    public EmergencyRequest(Integer id, Integer citizenId, Integer disasterId, String emergencyType,
                            String location, String description, String status) {
        this.id = id;
        this.citizenId = citizenId;
        this.disasterId = disasterId;
        this.emergencyType = emergencyType;
        this.location = location;
        this.description = description;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getCitizenId() { return citizenId; }
    public void setCitizenId(Integer citizenId) { this.citizenId = citizenId; }
    public Integer getDisasterId() { return disasterId; }
    public void setDisasterId(Integer disasterId) { this.disasterId = disasterId; }
    public String getEmergencyType() { return emergencyType; }
    public void setEmergencyType(String emergencyType) { this.emergencyType = emergencyType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
