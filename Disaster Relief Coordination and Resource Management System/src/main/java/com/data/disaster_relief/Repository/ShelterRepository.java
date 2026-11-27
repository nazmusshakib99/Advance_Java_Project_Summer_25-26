package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Shelter;
import com.data.disaster_relief.Repository.Mapper.ShelterMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ShelterRepository {
    private final JdbcTemplate jdbcTemplate;
    public ShelterRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }
    private static final String GET_ALL = "SELECT id, name, location, capacity, available_spaces, status FROM shelters WHERE status = 'ACTIVE' ORDER BY name";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM shelters";
    public List<Shelter> findAvailable() { return jdbcTemplate.query(GET_ALL, new ShelterMapper()); }
    public int countAll() { return jdbcTemplate.queryForObject(COUNT_ALL, Integer.class); }
}

