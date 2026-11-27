package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.ManagedUser;
import com.data.disaster_relief.Repository.Mapper.ManagedUserMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class ManagedUserRepository {
    private final JdbcTemplate jdbcTemplate;
    public ManagedUserRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL =
            "SELECT u.id, u.name, u.email, u.phone, u.address, u.enabled, r.name AS role_name " +
                    "FROM users u JOIN roles r ON u.role_id = r.id ORDER BY u.id DESC";
    private static final String GET_ONE =
            "SELECT u.id, u.name, u.email, u.phone, u.address, u.enabled, r.name AS role_name " +
                    "FROM users u JOIN roles r ON u.role_id = r.id WHERE u.id = ?";
    private static final String GET_USERNAME_BY_ID = "SELECT username FROM users WHERE id = ?";
    // username is set equal to email, same convention used for citizens.
    private static final String INSERT_ONE =
            "INSERT INTO users (username, name, email, phone, password, address, role_id, enabled) " +
                    "VALUES (?, ?, ?, ?, ?, ?, (SELECT id FROM roles WHERE name = ?), TRUE)";
    private static final String INSERT_AUTHORITY = "INSERT INTO authorities (username, authority) VALUES (?, ?)";
    private static final String DELETE_AUTHORITIES = "DELETE FROM authorities WHERE username = ?";
    private static final String UPDATE_ONE =
            "UPDATE users SET name = ?, phone = ?, address = ?, enabled = ?, role_id = (SELECT id FROM roles WHERE name = ?) WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM users WHERE id = ?";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM users";

    public List<ManagedUser> findAll() { return jdbcTemplate.query(GET_ALL, new ManagedUserMapper()); }
    public ManagedUser findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new ManagedUserMapper(), id); }
    public String findUsernameById(int id) { return jdbcTemplate.queryForObject(GET_USERNAME_BY_ID, String.class, id); }
    public int countAll() { return jdbcTemplate.queryForObject(COUNT_ALL, Integer.class); }


    @Transactional
    public int save(ManagedUser user) {
        int rows = jdbcTemplate.update(INSERT_ONE, user.getEmail(), user.getName(), user.getEmail(), user.getPhone(),
                user.getPassword(), user.getAddress(), user.getRoleName().toUpperCase());
        jdbcTemplate.update(INSERT_AUTHORITY, user.getEmail(), "ROLE_" + user.getRoleName().toUpperCase());
        return rows;
    }


    @Transactional
    public int update(ManagedUser user, int id) {
        int rows = jdbcTemplate.update(UPDATE_ONE, user.getName(), user.getPhone(), user.getAddress(),
                user.getEnabled(), user.getRoleName().toUpperCase(), id);

        String username = findUsernameById(id);
        jdbcTemplate.update(DELETE_AUTHORITIES, username);
        jdbcTemplate.update(INSERT_AUTHORITY, username, "ROLE_" + user.getRoleName().toUpperCase());

        return rows;
    }

    @Transactional
    public int delete(int id) {
        String username = findUsernameById(id);
        jdbcTemplate.update(DELETE_AUTHORITIES, username);
        return jdbcTemplate.update(DELETE_ONE, id);
    }
}
