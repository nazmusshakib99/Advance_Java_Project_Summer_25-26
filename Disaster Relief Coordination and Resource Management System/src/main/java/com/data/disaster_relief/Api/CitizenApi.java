package com.data.disaster_relief.Api;

import com.data.disaster_relief.Domain.Citizen;
import com.data.disaster_relief.Domain.Disaster;
import com.data.disaster_relief.Domain.EmergencyRequest;
import com.data.disaster_relief.Domain.Shelter;
import com.data.disaster_relief.Service.CitizenService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citizen")
public class CitizenApi {

    private final CitizenService citizenService;

    public CitizenApi(CitizenService citizenService) {
        this.citizenService = citizenService;
    }


    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody Citizen citizen) {

        citizenService.register(citizen);

        return ResponseEntity.ok(
                "Citizen registered successfully."
        );
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(Authentication authentication) {

        return ResponseEntity.ok(
                "Login successful. Welcome, " + authentication.getName() + "."
        );
    }



    @GetMapping("/citizens/{id}")
    public ResponseEntity<Citizen> getProfile(
            @PathVariable int id) {

        return ResponseEntity.ok(
                citizenService.findById(id)
        );
    }


    @PutMapping("/citizens/{id}")
    public ResponseEntity<String> updateProfile(
            @Valid @RequestBody Citizen citizen,
            @PathVariable int id,
            Authentication authentication) {

        citizenService.update(
                citizen,
                id,
                authentication
        );

        return ResponseEntity.ok(
                "Citizen profile updated successfully."
        );
    }


    @PostMapping("/emergency-requests")
    public ResponseEntity<String> submitEmergency(
            @Valid @RequestBody EmergencyRequest request,
            Authentication authentication) {

        citizenService.submitEmergency(
                request,
                authentication
        );

        return ResponseEntity.ok(
                "Emergency request submitted successfully."
        );
    }


    @GetMapping("/emergency-requests")
    public ResponseEntity<List<EmergencyRequest>>
    getCitizenRequests(
            Authentication authentication) {

        return ResponseEntity.ok(
                citizenService.findEmergencyRequests(
                        authentication
                )
        );
    }


    @GetMapping("/emergency-requests/{id}")
    public ResponseEntity<EmergencyRequest> getRequest(
            @PathVariable int id,
            Authentication authentication) {

        return ResponseEntity.ok(
                citizenService.findEmergencyRequestById(
                        id,
                        authentication
                )
        );
    }


    @PutMapping("/emergency-requests/{id}")
    public ResponseEntity<String> updateRequest(
            @Valid @RequestBody EmergencyRequest request,
            @PathVariable int id,
            Authentication authentication) {

        citizenService.updateEmergencyRequest(
                request,
                id,
                authentication
        );

        return ResponseEntity.ok(
                "Emergency request updated successfully."
        );
    }


    @DeleteMapping("/emergency-requests/{id}")
    public ResponseEntity<String> cancelRequest(
            @PathVariable int id,
            Authentication authentication) {

        citizenService.cancelEmergencyRequest(
                id,
                authentication
        );

        return ResponseEntity.ok(
                "Emergency request cancelled successfully."
        );
    }

    @GetMapping("/shelters")
    public ResponseEntity<List<Shelter>> getAvailableShelters() {

        return ResponseEntity.ok(
                citizenService.getAvailableShelters()
        );
    }


    @GetMapping("/disasters")
    public ResponseEntity<List<Disaster>> getDisasters() {

        return ResponseEntity.ok(
                citizenService.getActiveDisasters()
        );
    }
}