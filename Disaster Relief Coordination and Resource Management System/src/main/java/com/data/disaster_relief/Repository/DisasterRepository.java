package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Disaster;
import com.data.disaster_relief.Repository.Mapper.DisasterMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class DisasterRepository {
    private final JdbcTemplate jdbcTemplate;
    public DisasterRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }
    private static final String GET_ACTIVE = "SELECT id, name, category, description, affected_area, status FROM disasters WHERE status = 'ACTIVE' ORDER BY id DESC";


    public List<Disaster> findActive() { return jdbcTemplate.query(GET_ACTIVE, new DisasterMapper()); }



    private static final String GET_ALL = "SELECT id, name, category, description, affected_area, status FROM disasters ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, name, category, description, affected_area, status FROM disasters WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO disasters (name, category, description, affected_area, status) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE_ONE = "UPDATE disasters SET name = ?, category = ?, description = ?, affected_area = ?, status = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM disasters WHERE id = ?";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM disasters";

    public List<Disaster> findAll() { return jdbcTemplate.query(GET_ALL, new DisasterMapper()); }
    public Disaster findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new DisasterMapper(), id); }

    public int save(Disaster disaster) {
        return jdbcTemplate.update(INSERT_ONE, disaster.getName(), disaster.getCategory(), disaster.getDescription(),
                disaster.getAffectedArea(), disaster.getStatus() == null ? "ACTIVE" : disaster.getStatus());
    }

    public int update(Disaster disaster, int id) {
        return jdbcTemplate.update(UPDATE_ONE, disaster.getName(), disaster.getCategory(), disaster.getDescription(),
                disaster.getAffectedArea(), disaster.getStatus(), id);
    }

    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
    public int countAll() { return jdbcTemplate.queryForObject(COUNT_ALL, Integer.class); }
}