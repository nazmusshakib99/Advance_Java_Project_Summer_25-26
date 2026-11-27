package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.DisasterCategory;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisasterCategoryMapper implements RowMapper<DisasterCategory> {
    @Override
    public DisasterCategory mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new DisasterCategory(rs.getInt("id"), rs.getString("name"), rs.getString("description"));
    }
}
