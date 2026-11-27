package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Citizen;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CitizenMapper implements RowMapper<Citizen> {
    @Override
    public Citizen mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Citizen(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("phone"), rs.getString("password"), rs.getString("address"));
    }
}

