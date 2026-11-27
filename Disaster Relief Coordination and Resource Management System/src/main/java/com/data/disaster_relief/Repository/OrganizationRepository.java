package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Organization;
import com.data.disaster_relief.Repository.Mapper.OrganizationMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrganizationRepository {
    private final JdbcTemplate jdbcTemplate;
    public OrganizationRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, name, type, contact_person, email, phone, address, status FROM organizations ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, name, type, contact_person, email, phone, address, status FROM organizations WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO organizations (name, type, contact_person, email, phone, address, status) VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')";
    private static final String UPDATE_ONE = "UPDATE organizations SET name = ?, type = ?, contact_person = ?, email = ?, phone = ?, address = ?, status = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM organizations WHERE id = ?";

    public List<Organization> findAll() { return jdbcTemplate.query(GET_ALL, new OrganizationMapper()); }
    public Organization findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new OrganizationMapper(), id); }

    public int save(Organization organization) {
        return jdbcTemplate.update(INSERT_ONE, organization.getName(), organization.getType(), organization.getContactPerson(),
                organization.getEmail(), organization.getPhone(), organization.getAddress());
    }

    public int update(Organization organization, int id) {
        return jdbcTemplate.update(UPDATE_ONE, organization.getName(), organization.getType(), organization.getContactPerson(),
                organization.getEmail(), organization.getPhone(), organization.getAddress(), organization.getStatus(), id);
    }

    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }
}
