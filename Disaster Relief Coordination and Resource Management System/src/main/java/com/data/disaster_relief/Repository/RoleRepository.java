package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Role;
import com.data.disaster_relief.Repository.Mapper.RoleMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleRepository {
    private final JdbcTemplate jdbcTemplate;
    public RoleRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, name FROM roles ORDER BY id";
    private static final String GET_ONE = "SELECT id, name FROM roles WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO roles (name) VALUES (?)";
    private static final String UPDATE_ONE = "UPDATE roles SET name = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM roles WHERE id = ?";

    public List<Role> findAll() { return jdbcTemplate.query(GET_ALL, new RoleMapper()); }
    public Role findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new RoleMapper(), id); }
    public int save(Role role) { return jdbcTemplate.update(INSERT_ONE, role.getName().toUpperCase()); }
    public int update(Role role, int id) { return jdbcTemplate.update(UPDATE_ONE, role.getName().toUpperCase(), id); }
    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
}
