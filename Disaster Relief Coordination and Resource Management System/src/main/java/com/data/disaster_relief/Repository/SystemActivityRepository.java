package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.SystemActivity;
import com.data.disaster_relief.Repository.Mapper.SystemActivityMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SystemActivityRepository {
    private final JdbcTemplate jdbcTemplate;
    public SystemActivityRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, username, action, created_at FROM system_activities ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, username, action, created_at FROM system_activities WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO system_activities (username, action) VALUES (?, ?)";


    public List<SystemActivity> findAll() { return jdbcTemplate.query(GET_ALL, new SystemActivityMapper()); }
    public SystemActivity findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new SystemActivityMapper(), id); }


    public int save(String username, String action) { return jdbcTemplate.update(INSERT_ONE, username, action); }
}
