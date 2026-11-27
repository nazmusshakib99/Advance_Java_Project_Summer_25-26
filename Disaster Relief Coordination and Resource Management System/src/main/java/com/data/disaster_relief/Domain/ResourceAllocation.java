package com.data.disaster_relief.Domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ResourceAllocation {
    private Integer id;

    @NotNull(message = "Resource id is required")
    private Integer resourceId;

    @NotNull(message = "Allocated quantity is required")
    @Min(value = 1, message = "Allocated quantity must be at least 1")
    private Integer allocatedQuantity;

    @NotBlank(message = "Target type is required")
    @Size(max = 30, message = "Target type cannot exceed 30 characters")
    private String targetType;

    @NotBlank(message = "Target reference is required")
    @Size(max = 255, message = "Target reference cannot exceed 255 characters")
    private String targetReference;

    private String status;

    public ResourceAllocation() { }

    public ResourceAllocation(Integer id, Integer resourceId, Integer allocatedQuantity,
                               String targetType, String targetReference, String status) {
        this.id = id;
        this.resourceId = resourceId;
        this.allocatedQuantity = allocatedQuantity;
        this.targetType = targetType;
        this.targetReference = targetReference;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getResourceId() { return resourceId; }
    public void setResourceId(Integer resourceId) { this.resourceId = resourceId; }
    public Integer getAllocatedQuantity() { return allocatedQuantity; }
    public void setAllocatedQuantity(Integer allocatedQuantity) { this.allocatedQuantity = allocatedQuantity; }
    public String getTargetType() { return targetType; }
    public void setTargetType(String targetType) { this.targetType = targetType; }
    public String getTargetReference() { return targetReference; }
    public void setTargetReference(String targetReference) { this.targetReference = targetReference; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
