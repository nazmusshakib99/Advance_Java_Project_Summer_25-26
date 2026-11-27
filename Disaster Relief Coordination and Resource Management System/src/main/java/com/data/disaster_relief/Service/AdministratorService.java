package com.data.disaster_relief.Service;

import com.data.disaster_relief.Domain.DisasterCategory;
import com.data.disaster_relief.Domain.ManagedUser;
import com.data.disaster_relief.Domain.Organization;
import com.data.disaster_relief.Domain.Report;
import com.data.disaster_relief.Domain.Role;
import com.data.disaster_relief.Domain.SystemActivity;

import com.data.disaster_relief.Repository.DisasterCategoryRepository;
import com.data.disaster_relief.Repository.DisasterRepository;
import com.data.disaster_relief.Repository.EmergencyRequestRepository;
import com.data.disaster_relief.Repository.ManagedUserRepository;
import com.data.disaster_relief.Repository.OrganizationRepository;
import com.data.disaster_relief.Repository.ReliefRequestRepository;
import com.data.disaster_relief.Repository.ReportRepository;
import com.data.disaster_relief.Repository.RoleRepository;
import com.data.disaster_relief.Repository.ShelterRepository;
import com.data.disaster_relief.Repository.SystemActivityRepository;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AdministratorService {

    private final ManagedUserRepository managedUserRepository;
    private final RoleRepository roleRepository;
    private final OrganizationRepository organizationRepository;
    private final DisasterCategoryRepository disasterCategoryRepository;
    private final SystemActivityRepository systemActivityRepository;
    private final ReportRepository reportRepository;
    private final PasswordEncoder passwordEncoder;

    // Repositories only needed to gather counts for Generate Reports.
    private final DisasterRepository disasterRepository;
    private final ShelterRepository shelterRepository;
    private final EmergencyRequestRepository emergencyRequestRepository;
    private final ReliefRequestRepository reliefRequestRepository;

    public AdministratorService(
            ManagedUserRepository managedUserRepository,
            RoleRepository roleRepository,
            OrganizationRepository organizationRepository,
            DisasterCategoryRepository disasterCategoryRepository,
            SystemActivityRepository systemActivityRepository,
            ReportRepository reportRepository,
            PasswordEncoder passwordEncoder,
            DisasterRepository disasterRepository,
            ShelterRepository shelterRepository,
            EmergencyRequestRepository emergencyRequestRepository,
            ReliefRequestRepository reliefRequestRepository) {

        this.managedUserRepository = managedUserRepository;
        this.roleRepository = roleRepository;
        this.organizationRepository = organizationRepository;
        this.disasterCategoryRepository = disasterCategoryRepository;
        this.systemActivityRepository = systemActivityRepository;
        this.reportRepository = reportRepository;
        this.passwordEncoder = passwordEncoder;
        this.disasterRepository = disasterRepository;
        this.shelterRepository = shelterRepository;
        this.emergencyRequestRepository = emergencyRequestRepository;
        this.reliefRequestRepository = reliefRequestRepository;
    }

    // ==============================
    // MANAGE USERS
    // ==============================

    // Create User (any role - Citizen, Relief Coordinator or Administrator)
    public int createUser(ManagedUser user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return managedUserRepository.save(user);
    }

    // Find All Users
    public List<ManagedUser> findAllUsers() {
        return managedUserRepository.findAll();
    }

    // Find User by ID
    public ManagedUser findUserById(int id) {
        return managedUserRepository.findById(id);
    }

    // Update User
    public int updateUser(ManagedUser user, int id) {
        return managedUserRepository.update(user, id);
    }

    // Delete User
    public int deleteUser(int id) {
        return managedUserRepository.delete(id);
    }

    // ==============================
    // MANAGE ROLES
    // ==============================

    // Create Role
    public int createRole(Role role) {
        return roleRepository.save(role);
    }

    // Find All Roles
    public List<Role> findAllRoles() {
        return roleRepository.findAll();
    }

    // Find Role by ID
    public Role findRoleById(int id) {
        return roleRepository.findById(id);
    }

    // Update Role
    public int updateRole(Role role, int id) {
        return roleRepository.update(role, id);
    }

    // Delete Role
    public int deleteRole(int id) {
        return roleRepository.delete(id);
    }

    // ==============================
    // MANAGE ORGANIZATIONS
    // ==============================

    // Create Organization
    public int createOrganization(Organization organization) {
        return organizationRepository.save(organization);
    }

    // Find All Organizations
    public List<Organization> findAllOrganizations() {
        return organizationRepository.findAll();
    }

    // Find Organization by ID
    public Organization findOrganizationById(int id) {
        return organizationRepository.findById(id);
    }

    // Update Organization
    public int updateOrganization(Organization organization, int id) {
        return organizationRepository.update(organization, id);
    }

    // Delete Organization
    public int deleteOrganization(int id) {
        return organizationRepository.delete(id);
    }

    // ==============================
    // MANAGE DISASTER CATEGORIES
    // ==============================

    // Create Disaster Category
    public int createDisasterCategory(DisasterCategory category) {
        return disasterCategoryRepository.save(category);
    }

    // Find All Disaster Categories
    public List<DisasterCategory> findAllDisasterCategories() {
        return disasterCategoryRepository.findAll();
    }

    // Find Disaster Category by ID
    public DisasterCategory findDisasterCategoryById(int id) {
        return disasterCategoryRepository.findById(id);
    }

    // Update Disaster Category
    public int updateDisasterCategory(DisasterCategory category, int id) {
        return disasterCategoryRepository.update(category, id);
    }

    // Delete Disaster Category
    public int deleteDisasterCategory(int id) {
        return disasterCategoryRepository.delete(id);
    }

    // ==============================
    // VIEW SYSTEM ACTIVITIES (Read only)
    // ==============================

    // Find All System Activities
    public List<SystemActivity> findAllSystemActivities() {
        return systemActivityRepository.findAll();
    }

    // Find System Activity by ID
    public SystemActivity findSystemActivityById(int id) {
        return systemActivityRepository.findById(id);
    }

    // ==============================
    // GENERATE REPORTS (Create/Read only)
    // ==============================

    // Generate a system-wide summary report
    public int generateReport(Report report, Authentication authentication) {

        String summary =
                "Total Users: " + managedUserRepository.countAll() +
                ", Total Disasters: " + disasterRepository.countAll() +
                ", Total Shelters: " + shelterRepository.countAll() +
                ", Total Emergency Requests: " + emergencyRequestRepository.countAll() +
                ", Total Relief Requests: " + reliefRequestRepository.countAll();

        report.setGeneratedBy(authentication.getName());
        report.setSummary(summary);

        return reportRepository.save(report);
    }

    // Find All Reports
    public List<Report> findAllReports() {
        return reportRepository.findAll();
    }

    // Find Report by ID
    public Report findReportById(int id) {
        return reportRepository.findById(id);
    }
}
