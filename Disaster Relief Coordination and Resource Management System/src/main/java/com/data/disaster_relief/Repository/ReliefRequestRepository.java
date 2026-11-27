package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.ReliefRequest;
import com.data.disaster_relief.Repository.Mapper.ReliefRequestMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReliefRequestRepository {
    private final JdbcTemplate jdbcTemplate;
    public ReliefRequestRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, citizen_id, disaster_id, request_type, description, quantity_needed, location, status FROM relief_requests ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, citizen_id, disaster_id, request_type, description, quantity_needed, location, status FROM relief_requests WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO relief_requests (citizen_id, disaster_id, request_type, description, quantity_needed, location, status) VALUES (?, ?, ?, ?, ?, ?, 'PENDING')";
    private static final String UPDATE_ONE = "UPDATE relief_requests SET citizen_id = ?, disaster_id = ?, request_type = ?, description = ?, quantity_needed = ?, location = ?, status = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM relief_requests WHERE id = ?";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM relief_requests";

    public List<ReliefRequest> findAll() { return jdbcTemplate.query(GET_ALL, new ReliefRequestMapper()); }
    public ReliefRequest findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new ReliefRequestMapper(), id); }

    public int save(ReliefRequest request) {
        return jdbcTemplate.update(INSERT_ONE, request.getCitizenId(), request.getDisasterId(), request.getRequestType(),
                request.getDescription(), request.getQuantityNeeded(), request.getLocation());
    }

    public int update(ReliefRequest request, int id) {
        return jdbcTemplate.update(UPDATE_ONE, request.getCitizenId(), request.getDisasterId(), request.getRequestType(),
                request.getDescription(), request.getQuantityNeeded(), request.getLocation(), request.getStatus(), id);
    }

    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
    public int countAll() { return jdbcTemplate.queryForObject(COUNT_ALL, Integer.class); }
}
