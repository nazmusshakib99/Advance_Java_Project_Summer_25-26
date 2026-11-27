package com.data.disaster_relief.Service;

import com.data.disaster_relief.Domain.Citizen;
import com.data.disaster_relief.Domain.Disaster;
import com.data.disaster_relief.Domain.EmergencyRequest;
import com.data.disaster_relief.Domain.Shelter;
import com.data.disaster_relief.Repository.CitizenRepository;
import com.data.disaster_relief.Repository.DisasterRepository;
import com.data.disaster_relief.Repository.EmergencyRequestRepository;
import com.data.disaster_relief.Repository.ShelterRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CitizenService {

    private final CitizenRepository citizenRepository;
    private final EmergencyRequestRepository emergencyRequestRepository;
    private final ShelterRepository shelterRepository;
    private final DisasterRepository disasterRepository;
    private final PasswordEncoder passwordEncoder;

    public CitizenService(
            CitizenRepository citizenRepository,
            EmergencyRequestRepository emergencyRequestRepository,
            ShelterRepository shelterRepository,
            DisasterRepository disasterRepository,
            PasswordEncoder passwordEncoder) {

        this.citizenRepository = citizenRepository;
        this.emergencyRequestRepository = emergencyRequestRepository;
        this.shelterRepository = shelterRepository;
        this.disasterRepository = disasterRepository;
        this.passwordEncoder = passwordEncoder;
    }



    // Register Citizen
    public int register(Citizen citizen) {

        citizen.setPassword(
                passwordEncoder.encode(citizen.getPassword())
        );

        return citizenRepository.save(citizen);
    }

    // Find Citizen by ID
    public Citizen findById(int id) {

        return citizenRepository.findById(id);
    }

    // Update Citizen Profile
    public int update(
            Citizen citizen,
            int id,
            Authentication authentication) {

        Citizen existing = citizenRepository.findById(id);

        checkOwnership(existing, authentication);

        return citizenRepository.update(citizen, id);
    }

    // ==============================
    // EMERGENCY REQUEST
    // ==============================

    // Submit Emergency Request
    public int submitEmergency(
            EmergencyRequest request,
            Authentication authentication) {

        Citizen citizen =
                citizenRepository.findByEmail(
                        authentication.getName()
                );

        request.setCitizenId(citizen.getId());

        return emergencyRequestRepository.save(request);
    }

    // Find Emergency Requests
    public List<EmergencyRequest> findEmergencyRequests(
            Authentication authentication) {

        Citizen citizen =
                citizenRepository.findByEmail(
                        authentication.getName()
                );

        return emergencyRequestRepository.findByCitizen(
                citizen.getId()
        );
    }

    // Find Emergency Request by ID
    public EmergencyRequest findEmergencyRequestById(
            int id,
            Authentication authentication) {

        Citizen citizen =
                citizenRepository.findByEmail(
                        authentication.getName()
                );

        return emergencyRequestRepository.findById(
                id,
                citizen.getId()
        );
    }

    // Update Emergency Request
    public int updateEmergencyRequest(
            EmergencyRequest request,
            int id,
            Authentication authentication) {

        Citizen citizen =
                citizenRepository.findByEmail(
                        authentication.getName()
                );

        request.setCitizenId(citizen.getId());

        return emergencyRequestRepository.update(
                request,
                id,
                citizen.getId()
        );
    }

    // Cancel Emergency Request
    public int cancelEmergencyRequest(
            int id,
            Authentication authentication) {

        Citizen citizen =
                citizenRepository.findByEmail(
                        authentication.getName()
                );

        return emergencyRequestRepository.delete(
                id,
                citizen.getId()
        );
    }

    // ==============================
    // SHELTER
    // ==============================

    // Find Available Shelters
    public List<Shelter> getAvailableShelters() {

        return shelterRepository.findAvailable();
    }



    // Find Active Disasters
    public List<Disaster> getActiveDisasters() {

        return disasterRepository.findActive();
    }



    private void checkOwnership(
            Citizen citizen,
            Authentication authentication) {

        if (!citizen.getEmail().equalsIgnoreCase(
                authentication.getName())) {

            throw new AccessDeniedException(
                    "You can access only your own profile."
            );
        }
    }

}
