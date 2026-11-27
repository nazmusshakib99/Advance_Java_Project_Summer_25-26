package com.data.disaster_relief.Api;

import com.data.disaster_relief.Domain.Disaster;
import com.data.disaster_relief.Domain.EmergencyRequest;
import com.data.disaster_relief.Domain.ReliefRequest;
import com.data.disaster_relief.Domain.Resource;
import com.data.disaster_relief.Domain.ResourceAllocation;
import com.data.disaster_relief.Domain.VolunteerTask;
import com.data.disaster_relief.Service.ReliefCoordinatorService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coordinator")
public class ReliefCoordinatorApi {

    private final ReliefCoordinatorService reliefCoordinatorService;

    public ReliefCoordinatorApi(ReliefCoordinatorService reliefCoordinatorService) {
        this.reliefCoordinatorService = reliefCoordinatorService;
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(Authentication authentication) {

        return ResponseEntity.ok(
                "Login successful. Welcome, " + authentication.getName() + "."
        );
    }


    @PostMapping("/emergency-requests")
    public ResponseEntity<String> createEmergencyRequest(
            @Valid @RequestBody EmergencyRequest request) {

        reliefCoordinatorService.createEmergencyRequest(request);

        return ResponseEntity.ok(
                "Emergency request logged successfully."
        );
    }


    @GetMapping("/emergency-requests")
    public ResponseEntity<List<EmergencyRequest>> getAllEmergencyRequests() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllEmergencyRequests()
        );
    }


    @GetMapping("/emergency-requests/{id}")
    public ResponseEntity<EmergencyRequest> getEmergencyRequest(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findEmergencyRequestById(id)
        );
    }


    @PutMapping("/emergency-requests/{id}")
    public ResponseEntity<String> updateEmergencyRequest(
            @Valid @RequestBody EmergencyRequest request,
            @PathVariable int id) {

        reliefCoordinatorService.updateEmergencyRequest(request, id);

        return ResponseEntity.ok(
                "Emergency request updated successfully."
        );
    }


    @DeleteMapping("/emergency-requests/{id}")
    public ResponseEntity<String> deleteEmergencyRequest(
            @PathVariable int id) {

        reliefCoordinatorService.deleteEmergencyRequest(id);

        return ResponseEntity.ok(
                "Emergency request deleted successfully."
        );
    }


    @PostMapping("/relief-requests")
    public ResponseEntity<String> createReliefRequest(
            @Valid @RequestBody ReliefRequest request) {

        reliefCoordinatorService.createReliefRequest(request);

        return ResponseEntity.ok(
                "Relief request created successfully."
        );
    }


    @GetMapping("/relief-requests")
    public ResponseEntity<List<ReliefRequest>> getAllReliefRequests() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllReliefRequests()
        );
    }

    @GetMapping("/relief-requests/{id}")
    public ResponseEntity<ReliefRequest> getReliefRequest(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findReliefRequestById(id)
        );
    }

    @PutMapping("/relief-requests/{id}")
    public ResponseEntity<String> updateReliefRequest(
            @Valid @RequestBody ReliefRequest request,
            @PathVariable int id) {

        reliefCoordinatorService.updateReliefRequest(request, id);

        return ResponseEntity.ok(
                "Relief request updated successfully."
        );
    }

    @DeleteMapping("/relief-requests/{id}")
    public ResponseEntity<String> deleteReliefRequest(
            @PathVariable int id) {

        reliefCoordinatorService.deleteReliefRequest(id);

        return ResponseEntity.ok(
                "Relief request deleted successfully."
        );
    }


    @PostMapping("/resources")
    public ResponseEntity<String> createResource(
            @Valid @RequestBody Resource resource) {

        reliefCoordinatorService.createResource(resource);

        return ResponseEntity.ok(
                "Resource created successfully."
        );
    }


    @GetMapping("/resources")
    public ResponseEntity<List<Resource>> getAllResources() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllResources()
        );
    }


    @GetMapping("/resources/{id}")
    public ResponseEntity<Resource> getResource(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findResourceById(id)
        );
    }


    @PutMapping("/resources/{id}")
    public ResponseEntity<String> updateResource(
            @Valid @RequestBody Resource resource,
            @PathVariable int id) {

        reliefCoordinatorService.updateResource(resource, id);

        return ResponseEntity.ok(
                "Resource updated successfully."
        );
    }

    @DeleteMapping("/resources/{id}")
    public ResponseEntity<String> deleteResource(
            @PathVariable int id) {

        reliefCoordinatorService.deleteResource(id);

        return ResponseEntity.ok(
                "Resource deleted successfully."
        );
    }


    @PostMapping("/resource-allocations")
    public ResponseEntity<String> createResourceAllocation(
            @Valid @RequestBody ResourceAllocation allocation) {

        reliefCoordinatorService.createResourceAllocation(allocation);

        return ResponseEntity.ok(
                "Resource allocated successfully."
        );
    }


    @GetMapping("/resource-allocations")
    public ResponseEntity<List<ResourceAllocation>> getAllResourceAllocations() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllResourceAllocations()
        );
    }


    @GetMapping("/resource-allocations/{id}")
    public ResponseEntity<ResourceAllocation> getResourceAllocation(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findResourceAllocationById(id)
        );
    }


    @PutMapping("/resource-allocations/{id}")
    public ResponseEntity<String> updateResourceAllocation(
            @Valid @RequestBody ResourceAllocation allocation,
            @PathVariable int id) {

        reliefCoordinatorService.updateResourceAllocation(allocation, id);

        return ResponseEntity.ok(
                "Resource allocation updated successfully."
        );
    }


    @DeleteMapping("/resource-allocations/{id}")
    public ResponseEntity<String> deleteResourceAllocation(
            @PathVariable int id) {

        reliefCoordinatorService.deleteResourceAllocation(id);

        return ResponseEntity.ok(
                "Resource allocation deleted successfully."
        );
    }


    @PostMapping("/volunteer-tasks")
    public ResponseEntity<String> createVolunteerTask(
            @Valid @RequestBody VolunteerTask task) {

        reliefCoordinatorService.createVolunteerTask(task);

        return ResponseEntity.ok(
                "Volunteer task assigned successfully."
        );
    }


    @GetMapping("/volunteer-tasks")
    public ResponseEntity<List<VolunteerTask>> getAllVolunteerTasks() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllVolunteerTasks()
        );
    }


    @GetMapping("/volunteer-tasks/{id}")
    public ResponseEntity<VolunteerTask> getVolunteerTask(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findVolunteerTaskById(id)
        );
    }

    @PutMapping("/volunteer-tasks/{id}")
    public ResponseEntity<String> updateVolunteerTask(
            @Valid @RequestBody VolunteerTask task,
            @PathVariable int id) {

        reliefCoordinatorService.updateVolunteerTask(task, id);

        return ResponseEntity.ok(
                "Volunteer task updated successfully."
        );
    }


    @PostMapping("/disasters")
    public ResponseEntity<String> createDisaster(
            @Valid @RequestBody Disaster disaster) {

        reliefCoordinatorService.createDisaster(disaster);

        return ResponseEntity.ok(
                "Disaster information added successfully."
        );
    }


    @GetMapping("/disasters")
    public ResponseEntity<List<Disaster>> getAllDisasters() {

        return ResponseEntity.ok(
                reliefCoordinatorService.findAllDisasters()
        );
    }


    @GetMapping("/disasters/{id}")
    public ResponseEntity<Disaster> getDisaster(
            @PathVariable int id) {

        return ResponseEntity.ok(
                reliefCoordinatorService.findDisasterById(id)
        );
    }

    @PutMapping("/disasters/{id}")
    public ResponseEntity<String> updateDisaster(
            @Valid @RequestBody Disaster disaster,
            @PathVariable int id) {

        reliefCoordinatorService.updateDisaster(disaster, id);

        return ResponseEntity.ok(
                "Disaster information updated successfully."
        );
    }


    @DeleteMapping("/disasters/{id}")
    public ResponseEntity<String> deleteDisaster(
            @PathVariable int id) {

        reliefCoordinatorService.deleteDisaster(id);

        return ResponseEntity.ok(
                "Disaster deleted successfully."
        );
    }
}