package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Citizen;
import com.data.disaster_relief.Repository.Mapper.CitizenMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class CitizenRepository {
    private final JdbcTemplate jdbcTemplate;
    public CitizenRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ONE = "SELECT id, name, email, phone, password, address FROM users WHERE id = ? AND role_id = (SELECT id FROM roles WHERE name = 'CITIZEN')";
    private static final String GET_BY_EMAIL = "SELECT id, name, email, phone, password, address FROM users WHERE email = ? AND role_id = (SELECT id FROM roles WHERE name = 'CITIZEN')";

    // Columns: username, name, email, phone, password, address, enabled, role_id
    private static final String INSERT_ONE =
            "INSERT INTO users (username, name, email, phone, password, address, enabled, role_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?, true, (SELECT id FROM roles WHERE name = 'CITIZEN'))";
    private static final String INSERT_AUTHORITY = "INSERT INTO authorities (username, authority) VALUES (?, 'ROLE_CITIZEN')";
    private static final String UPDATE_ONE = "UPDATE users SET name = ?, phone = ?, address = ? WHERE id = ? AND role_id = (SELECT id FROM roles WHERE name = 'CITIZEN')";

    public Citizen findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new CitizenMapper(), id); }
    public Citizen findByEmail(String email) { return jdbcTemplate.queryForObject(GET_BY_EMAIL, new CitizenMapper(), email); }

    @Transactional
    public int save(Citizen citizen) {

        String username = citizen.getEmail();

        int rows = jdbcTemplate.update(
                INSERT_ONE,
                username,
                citizen.getName(),
                citizen.getEmail(),
                citizen.getPhone(),
                citizen.getPassword(),
                citizen.getAddress()
        );

        jdbcTemplate.update(INSERT_AUTHORITY, username);

        return rows;
    }

    public int update(Citizen citizen, int id) { return jdbcTemplate.update(UPDATE_ONE, citizen.getName(), citizen.getPhone(), citizen.getAddress(), id); }
}