package com.data.disaster_relief.Service;

import com.data.disaster_relief.Domain.Disaster;
import com.data.disaster_relief.Domain.EmergencyRequest;
import com.data.disaster_relief.Domain.ReliefRequest;
import com.data.disaster_relief.Domain.Resource;
import com.data.disaster_relief.Domain.ResourceAllocation;
import com.data.disaster_relief.Domain.VolunteerTask;

import com.data.disaster_relief.Repository.DisasterRepository;
import com.data.disaster_relief.Repository.EmergencyRequestRepository;
import com.data.disaster_relief.Repository.ReliefRequestRepository;
import com.data.disaster_relief.Repository.ResourceAllocationRepository;
import com.data.disaster_relief.Repository.ResourceRepository;
import com.data.disaster_relief.Repository.VolunteerTaskRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ReliefCoordinatorService {

    private final DisasterRepository disasterRepository;
    private final EmergencyRequestRepository emergencyRequestRepository;
    private final ReliefRequestRepository reliefRequestRepository;
    private final ResourceRepository resourceRepository;
    private final ResourceAllocationRepository resourceAllocationRepository;
    private final VolunteerTaskRepository volunteerTaskRepository;

    public ReliefCoordinatorService(
            DisasterRepository disasterRepository,
            EmergencyRequestRepository emergencyRequestRepository,
            ReliefRequestRepository reliefRequestRepository,
            ResourceRepository resourceRepository,
            ResourceAllocationRepository resourceAllocationRepository,
            VolunteerTaskRepository volunteerTaskRepository) {

        this.disasterRepository = disasterRepository;
        this.emergencyRequestRepository = emergencyRequestRepository;
        this.reliefRequestRepository = reliefRequestRepository;
        this.resourceRepository = resourceRepository;
        this.resourceAllocationRepository = resourceAllocationRepository;
        this.volunteerTaskRepository = volunteerTaskRepository;
    }

    // ==============================
    // MANAGE EMERGENCY REQUESTS
    // ==============================

    // Log Emergency Request (e.g. reported through another channel)
    public int createEmergencyRequest(EmergencyRequest request) {
        return emergencyRequestRepository.saveAny(request);
    }

    // Find All Emergency Requests
    public List<EmergencyRequest> findAllEmergencyRequests() {
        return emergencyRequestRepository.findAll();
    }

    // Find Emergency Request by ID
    public EmergencyRequest findEmergencyRequestById(int id) {
        return emergencyRequestRepository.findByIdAny(id);
    }

    // Update Emergency Request (e.g. change status, reassign disaster)
    public int updateEmergencyRequest(EmergencyRequest request, int id) {
        return emergencyRequestRepository.updateAny(request, id);
    }

    // Delete Emergency Request
    public int deleteEmergencyRequest(int id) {
        return emergencyRequestRepository.deleteAny(id);
    }

    // ==============================
    // MANAGE RELIEF REQUESTS
    // ==============================

    // Create Relief Request
    public int createReliefRequest(ReliefRequest request) {
        return reliefRequestRepository.save(request);
    }

    // Find All Relief Requests
    public List<ReliefRequest> findAllReliefRequests() {
        return reliefRequestRepository.findAll();
    }

    // Find Relief Request by ID
    public ReliefRequest findReliefRequestById(int id) {
        return reliefRequestRepository.findById(id);
    }

    // Update Relief Request
    public int updateReliefRequest(ReliefRequest request, int id) {
        return reliefRequestRepository.update(request, id);
    }

    // Delete Relief Request
    public int deleteReliefRequest(int id) {
        return reliefRequestRepository.delete(id);
    }

    // ==============================
    // MANAGE RESOURCES
    // ==============================

    // Create Resource
    public int createResource(Resource resource) {
        return resourceRepository.save(resource);
    }

    // Find All Resources
    public List<Resource> findAllResources() {
        return resourceRepository.findAll();
    }

    // Find Resource by ID
    public Resource findResourceById(int id) {
        return resourceRepository.findById(id);
    }

    // Update Resource
    public int updateResource(Resource resource, int id) {
        return resourceRepository.update(resource, id);
    }

    // Delete Resource
    public int deleteResource(int id) {
        return resourceRepository.delete(id);
    }

    // ==============================
    // ALLOCATE RESOURCES
    // ==============================

    // Allocate Resources to affected areas or requests
    public int createResourceAllocation(ResourceAllocation allocation) {

        int rows = resourceAllocationRepository.save(allocation);

        resourceAllocationRepository.decreaseResourceQuantity(
                allocation.getResourceId(),
                allocation.getAllocatedQuantity()
        );

        return rows;
    }

    // Find All Resource Allocations
    public List<ResourceAllocation> findAllResourceAllocations() {
        return resourceAllocationRepository.findAll();
    }

    // Find Resource Allocation by ID
    public ResourceAllocation findResourceAllocationById(int id) {
        return resourceAllocationRepository.findById(id);
    }

    // Update Resource Allocation
    public int updateResourceAllocation(ResourceAllocation allocation, int id) {
        return resourceAllocationRepository.update(allocation, id);
    }

    // Delete Resource Allocation
    public int deleteResourceAllocation(int id) {
        return resourceAllocationRepository.delete(id);
    }

    // ==============================
    // ASSIGN VOLUNTEER TASKS (Create/Read/Update only)
    // ==============================

    // Assign Volunteer Task
    public int createVolunteerTask(VolunteerTask task) {
        return volunteerTaskRepository.save(task);
    }

    // Find All Volunteer Tasks
    public List<VolunteerTask> findAllVolunteerTasks() {
        return volunteerTaskRepository.findAll();
    }

    // Find Volunteer Task by ID
    public VolunteerTask findVolunteerTaskById(int id) {
        return volunteerTaskRepository.findById(id);
    }

    // Update Volunteer Task
    public int updateVolunteerTask(VolunteerTask task, int id) {
        return volunteerTaskRepository.update(task, id);
    }

    // ==============================
    // MANAGE DISASTER INFORMATION
    // ==============================

    // Add Disaster Information
    public int createDisaster(Disaster disaster) {
        return disasterRepository.save(disaster);
    }

    // Find All Disasters
    public List<Disaster> findAllDisasters() {
        return disasterRepository.findAll();
    }

    // Find Disaster by ID
    public Disaster findDisasterById(int id) {
        return disasterRepository.findById(id);
    }

    // Update Disaster Information
    public int updateDisaster(Disaster disaster, int id) {
        return disasterRepository.update(disaster, id);
    }

    // Delete Disaster
    public int deleteDisaster(int id) {
        return disasterRepository.delete(id);
    }
}
