package com.data.disaster_relief.Api;

import com.data.disaster_relief.Domain.DisasterCategory;
import com.data.disaster_relief.Domain.ManagedUser;
import com.data.disaster_relief.Domain.Organization;
import com.data.disaster_relief.Domain.Report;
import com.data.disaster_relief.Domain.Role;
import com.data.disaster_relief.Domain.SystemActivity;
import com.data.disaster_relief.Service.AdministratorService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdministratorApi {

    private final AdministratorService administratorService;

    public AdministratorApi(AdministratorService administratorService) {
        this.administratorService = administratorService;
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(Authentication authentication) {

        return ResponseEntity.ok(
                "Login successful. Welcome, " + authentication.getName() + "."
        );
    }


    @PostMapping("/users")
    public ResponseEntity<String> createUser(
            @Valid @RequestBody ManagedUser user) {

        administratorService.createUser(user);

        return ResponseEntity.ok(
                "User created successfully."
        );
    }


    @GetMapping("/users")
    public ResponseEntity<List<ManagedUser>> getAllUsers() {

        return ResponseEntity.ok(
                administratorService.findAllUsers()
        );
    }


    @GetMapping("/users/{id}")
    public ResponseEntity<ManagedUser> getUser(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findUserById(id)
        );
    }


    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(
            @Valid @RequestBody ManagedUser user,
            @PathVariable int id) {

        administratorService.updateUser(user, id);

        return ResponseEntity.ok(
                "User updated successfully."
        );
    }


    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable int id) {

        administratorService.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully."
        );
    }


    @PostMapping("/roles")
    public ResponseEntity<String> createRole(
            @Valid @RequestBody Role role) {

        administratorService.createRole(role);

        return ResponseEntity.ok(
                "Role created successfully."
        );
    }


    @GetMapping("/roles")
    public ResponseEntity<List<Role>> getAllRoles() {

        return ResponseEntity.ok(
                administratorService.findAllRoles()
        );
    }


    @GetMapping("/roles/{id}")
    public ResponseEntity<Role> getRole(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findRoleById(id)
        );
    }


    @PutMapping("/roles/{id}")
    public ResponseEntity<String> updateRole(
            @Valid @RequestBody Role role,
            @PathVariable int id) {

        administratorService.updateRole(role, id);

        return ResponseEntity.ok(
                "Role updated successfully."
        );
    }


    @DeleteMapping("/roles/{id}")
    public ResponseEntity<String> deleteRole(
            @PathVariable int id) {

        administratorService.deleteRole(id);

        return ResponseEntity.ok(
                "Role deleted successfully."
        );
    }


    @PostMapping("/organizations")
    public ResponseEntity<String> createOrganization(
            @Valid @RequestBody Organization organization) {

        administratorService.createOrganization(organization);

        return ResponseEntity.ok(
                "Organization created successfully."
        );
    }


    @GetMapping("/organizations")
    public ResponseEntity<List<Organization>> getAllOrganizations() {

        return ResponseEntity.ok(
                administratorService.findAllOrganizations()
        );
    }


    @GetMapping("/organizations/{id}")
    public ResponseEntity<Organization> getOrganization(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findOrganizationById(id)
        );
    }


    @PutMapping("/organizations/{id}")
    public ResponseEntity<String> updateOrganization(
            @Valid @RequestBody Organization organization,
            @PathVariable int id) {

        administratorService.updateOrganization(organization, id);

        return ResponseEntity.ok(
                "Organization updated successfully."
        );
    }


    @DeleteMapping("/organizations/{id}")
    public ResponseEntity<String> deleteOrganization(
            @PathVariable int id) {

        administratorService.deleteOrganization(id);

        return ResponseEntity.ok(
                "Organization deleted successfully."
        );
    }


    @PostMapping("/disaster-categories")
    public ResponseEntity<String> createDisasterCategory(
            @Valid @RequestBody DisasterCategory category) {

        administratorService.createDisasterCategory(category);

        return ResponseEntity.ok(
                "Disaster category created successfully."
        );
    }


    @GetMapping("/disaster-categories")
    public ResponseEntity<List<DisasterCategory>> getAllDisasterCategories() {

        return ResponseEntity.ok(
                administratorService.findAllDisasterCategories()
        );
    }


    @GetMapping("/disaster-categories/{id}")
    public ResponseEntity<DisasterCategory> getDisasterCategory(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findDisasterCategoryById(id)
        );
    }


    @PutMapping("/disaster-categories/{id}")
    public ResponseEntity<String> updateDisasterCategory(
            @Valid @RequestBody DisasterCategory category,
            @PathVariable int id) {

        administratorService.updateDisasterCategory(category, id);

        return ResponseEntity.ok(
                "Disaster category updated successfully."
        );
    }

    @DeleteMapping("/disaster-categories/{id}")
    public ResponseEntity<String> deleteDisasterCategory(
            @PathVariable int id) {

        administratorService.deleteDisasterCategory(id);

        return ResponseEntity.ok(
                "Disaster category deleted successfully."
        );
    }


    @GetMapping("/activities")
    public ResponseEntity<List<SystemActivity>> getAllSystemActivities() {

        return ResponseEntity.ok(
                administratorService.findAllSystemActivities()
        );
    }


    @GetMapping("/activities/{id}")
    public ResponseEntity<SystemActivity> getSystemActivity(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findSystemActivityById(id)
        );
    }


    @PostMapping("/reports")
    public ResponseEntity<String> generateReport(
            @Valid @RequestBody Report report,
            Authentication authentication) {

        administratorService.generateReport(report, authentication);

        return ResponseEntity.ok(
                "Report generated successfully."
        );
    }


    @GetMapping("/reports")
    public ResponseEntity<List<Report>> getAllReports() {

        return ResponseEntity.ok(
                administratorService.findAllReports()
        );
    }


    @GetMapping("/reports/{id}")
    public ResponseEntity<Report> getReport(
            @PathVariable int id) {

        return ResponseEntity.ok(
                administratorService.findReportById(id)
        );
    }
}