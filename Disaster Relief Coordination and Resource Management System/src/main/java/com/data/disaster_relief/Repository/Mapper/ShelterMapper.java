package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Shelter;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ShelterMapper implements RowMapper<Shelter> {
    @Override
    public Shelter mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Shelter(rs.getInt("id"), rs.getString("name"), rs.getString("location"),
                rs.getInt("capacity"), rs.getInt("available_spaces"), rs.getString("status"));
    }
}
