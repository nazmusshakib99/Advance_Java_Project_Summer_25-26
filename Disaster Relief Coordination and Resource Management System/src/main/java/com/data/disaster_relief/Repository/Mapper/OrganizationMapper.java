package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Organization;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrganizationMapper implements RowMapper<Organization> {
    @Override
    public Organization mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Organization(rs.getInt("id"), rs.getString("name"), rs.getString("type"),
                rs.getString("contact_person"), rs.getString("email"), rs.getString("phone"),
                rs.getString("address"), rs.getString("status"));
    }
}
