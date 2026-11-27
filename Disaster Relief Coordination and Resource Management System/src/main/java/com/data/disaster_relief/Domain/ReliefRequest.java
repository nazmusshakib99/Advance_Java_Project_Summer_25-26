package com.data.disaster_relief.Domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class ReliefRequest {
    private Integer id;

    @NotNull(message = "Citizen id is required")
    private Integer citizenId;

    private Integer disasterId;

    @NotBlank(message = "Request type is required")
    @Size(max = 100, message = "Request type cannot exceed 100 characters")
    private String requestType;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters")
    private String description;

    @NotNull(message = "Quantity needed is required")
    @Min(value = 1, message = "Quantity needed must be at least 1")
    private Integer quantityNeeded;

    @NotBlank(message = "Location is required")
    @Size(max = 255, message = "Location cannot exceed 255 characters")
    private String location;

    private String status;

    public ReliefRequest() { }

    public ReliefRequest(Integer id, Integer citizenId, Integer disasterId, String requestType,
                          String description, Integer quantityNeeded, String location, String status) {
        this.id = id;
        this.citizenId = citizenId;
        this.disasterId = disasterId;
        this.requestType = requestType;
        this.description = description;
        this.quantityNeeded = quantityNeeded;
        this.location = location;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getCitizenId() { return citizenId; }
    public void setCitizenId(Integer citizenId) { this.citizenId = citizenId; }
    public Integer getDisasterId() { return disasterId; }
    public void setDisasterId(Integer disasterId) { this.disasterId = disasterId; }
    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getQuantityNeeded() { return quantityNeeded; }
    public void setQuantityNeeded(Integer quantityNeeded) { this.quantityNeeded = quantityNeeded; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
