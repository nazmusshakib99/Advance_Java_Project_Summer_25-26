package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Resource;
import com.data.disaster_relief.Repository.Mapper.ResourceMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceRepository {
    private final JdbcTemplate jdbcTemplate;
    public ResourceRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, name, type, quantity_available, unit, status FROM resources ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, name, type, quantity_available, unit, status FROM resources WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO resources (name, type, quantity_available, unit, status) VALUES (?, ?, ?, ?, 'AVAILABLE')";
    private static final String UPDATE_ONE = "UPDATE resources SET name = ?, type = ?, quantity_available = ?, unit = ?, status = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM resources WHERE id = ?";

    public List<Resource> findAll() { return jdbcTemplate.query(GET_ALL, new ResourceMapper()); }
    public Resource findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new ResourceMapper(), id); }

    public int save(Resource resource) {
        return jdbcTemplate.update(INSERT_ONE, resource.getName(), resource.getType(), resource.getQuantityAvailable(), resource.getUnit());
    }

    public int update(Resource resource, int id) {
        return jdbcTemplate.update(UPDATE_ONE, resource.getName(), resource.getType(), resource.getQuantityAvailable(),
                resource.getUnit(), resource.getStatus(), id);
    }

    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
}
