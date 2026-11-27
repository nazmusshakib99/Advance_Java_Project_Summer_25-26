package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.SystemActivity;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class SystemActivityMapper implements RowMapper<SystemActivity> {
    @Override
    public SystemActivity mapRow(ResultSet rs, int rowNum) throws SQLException {
        Timestamp createdAt = rs.getTimestamp("created_at");
        return new SystemActivity(rs.getInt("id"), rs.getString("username"), rs.getString("action"),
                createdAt == null ? null : createdAt.toLocalDateTime());
    }
}
