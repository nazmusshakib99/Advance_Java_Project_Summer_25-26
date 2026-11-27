package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.EmergencyRequest;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmergencyRequestMapper implements RowMapper<EmergencyRequest> {
    @Override
    public EmergencyRequest mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new EmergencyRequest(rs.getInt("id"), rs.getInt("citizen_id"), rs.getInt("disaster_id"),
                rs.getString("emergency_type"), rs.getString("location"), rs.getString("description"), rs.getString("status"));
    }
}

