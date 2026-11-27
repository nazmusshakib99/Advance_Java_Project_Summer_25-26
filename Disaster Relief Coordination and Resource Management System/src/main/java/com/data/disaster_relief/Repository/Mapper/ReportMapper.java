package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Report;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class ReportMapper implements RowMapper<Report> {
    @Override
    public Report mapRow(ResultSet rs, int rowNum) throws SQLException {
        Timestamp generatedAt = rs.getTimestamp("generated_at");
        return new Report(rs.getInt("id"), rs.getString("title"), rs.getString("type"),
                rs.getString("generated_by"), rs.getString("summary"),
                generatedAt == null ? null : generatedAt.toLocalDateTime());
    }
}
