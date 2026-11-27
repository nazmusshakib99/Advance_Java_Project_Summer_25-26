package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.DisasterCategory;
import com.data.disaster_relief.Repository.Mapper.DisasterCategoryMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DisasterCategoryRepository {
    private final JdbcTemplate jdbcTemplate;
    public DisasterCategoryRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, name, description FROM disaster_categories ORDER BY name";
    private static final String GET_ONE = "SELECT id, name, description FROM disaster_categories WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO disaster_categories (name, description) VALUES (?, ?)";
    private static final String UPDATE_ONE = "UPDATE disaster_categories SET name = ?, description = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM disaster_categories WHERE id = ?";

    public List<DisasterCategory> findAll() { return jdbcTemplate.query(GET_ALL, new DisasterCategoryMapper()); }
    public DisasterCategory findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new DisasterCategoryMapper(), id); }
    public int save(DisasterCategory category) { return jdbcTemplate.update(INSERT_ONE, category.getName(), category.getDescription()); }
    public int update(DisasterCategory category, int id) { return jdbcTemplate.update(UPDATE_ONE, category.getName(), category.getDescription(), id); }
    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
}
