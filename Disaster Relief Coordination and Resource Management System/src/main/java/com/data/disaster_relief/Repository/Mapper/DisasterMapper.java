package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Disaster;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisasterMapper implements RowMapper<Disaster> {
    @Override
    public Disaster mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Disaster(rs.getInt("id"), rs.getString("name"), rs.getString("category"),
                rs.getString("description"), rs.getString("affected_area"), rs.getString("status"));
    }
}
