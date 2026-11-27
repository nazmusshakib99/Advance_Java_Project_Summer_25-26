package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.EmergencyRequest;
import com.data.disaster_relief.Repository.Mapper.EmergencyRequestMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EmergencyRequestRepository {
    private final JdbcTemplate jdbcTemplate;
    public EmergencyRequestRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ONE = "SELECT id, citizen_id, disaster_id, emergency_type, location, description, status FROM emergency_requests WHERE id = ? AND citizen_id = ?";
    private static final String GET_BY_CITIZEN = "SELECT id, citizen_id, disaster_id, emergency_type, location, description, status FROM emergency_requests WHERE citizen_id = ? ORDER BY id DESC";
    private static final String INSERT_ONE = "INSERT INTO emergency_requests (citizen_id, disaster_id, emergency_type, location, description, status) VALUES (?, ?, ?, ?, ?, 'PENDING')";
    private static final String UPDATE_ONE = "UPDATE emergency_requests SET disaster_id = ?, emergency_type = ?, location = ?, description = ? WHERE id = ? AND citizen_id = ? AND status = 'PENDING'";
    private static final String DELETE_ONE = "DELETE FROM emergency_requests WHERE id = ? AND citizen_id = ? AND status = 'PENDING'";

    public EmergencyRequest findById(int id, int citizenId) { return jdbcTemplate.queryForObject(GET_ONE, new EmergencyRequestMapper(), id, citizenId); }
    public List<EmergencyRequest> findByCitizen(int citizenId) { return jdbcTemplate.query(GET_BY_CITIZEN, new EmergencyRequestMapper(), citizenId); }
    public int save(EmergencyRequest request) { return jdbcTemplate.update(INSERT_ONE, request.getCitizenId(), request.getDisasterId(), request.getEmergencyType(), request.getLocation(), request.getDescription()); }
    public int update(EmergencyRequest request, int id, int citizenId) { return jdbcTemplate.update(UPDATE_ONE, request.getDisasterId(), request.getEmergencyType(), request.getLocation(), request.getDescription(), id, citizenId); }
    public int delete(int id, int citizenId) { return jdbcTemplate.update(DELETE_ONE, id, citizenId); }



    private static final String GET_ALL = "SELECT id, citizen_id, disaster_id, emergency_type, location, description, status FROM emergency_requests ORDER BY id DESC";
    private static final String GET_ONE_ANY = "SELECT id, citizen_id, disaster_id, emergency_type, location, description, status FROM emergency_requests WHERE id = ?";
    private static final String INSERT_ANY = "INSERT INTO emergency_requests (citizen_id, disaster_id, emergency_type, location, description, status) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_ANY = "UPDATE emergency_requests SET citizen_id = ?, disaster_id = ?, emergency_type = ?, location = ?, description = ?, status = ? WHERE id = ?";
    private static final String DELETE_ANY = "DELETE FROM emergency_requests WHERE id = ?";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM emergency_requests";

    public List<EmergencyRequest> findAll() { return jdbcTemplate.query(GET_ALL, new EmergencyRequestMapper()); }
    public EmergencyRequest findByIdAny(int id) { return jdbcTemplate.queryForObject(GET_ONE_ANY, new EmergencyRequestMapper(), id); }

    public int saveAny(EmergencyRequest request) {
        return jdbcTemplate.update(INSERT_ANY, request.getCitizenId(), request.getDisasterId(), request.getEmergencyType(),
                request.getLocation(), request.getDescription(), request.getStatus() == null ? "PENDING" : request.getStatus());
    }

    public int updateAny(EmergencyRequest request, int id) {
        return jdbcTemplate.update(UPDATE_ANY, request.getCitizenId(), request.getDisasterId(), request.getEmergencyType(),
                request.getLocation(), request.getDescription(), request.getStatus(), id);
    }

    public int deleteAny(int id) { return jdbcTemplate.update(DELETE_ANY, id); }
    public int countAll() { return jdbcTemplate.queryForObject(COUNT_ALL, Integer.class); }
}
