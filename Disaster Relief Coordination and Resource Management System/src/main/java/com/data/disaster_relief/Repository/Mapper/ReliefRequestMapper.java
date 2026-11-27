package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.ReliefRequest;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReliefRequestMapper implements RowMapper<ReliefRequest> {
    @Override
    public ReliefRequest mapRow(ResultSet rs, int rowNum) throws SQLException {
        Integer disasterId = (Integer) rs.getObject("disaster_id");
        return new ReliefRequest(rs.getInt("id"), rs.getInt("citizen_id"), disasterId,
                rs.getString("request_type"), rs.getString("description"),
                rs.getInt("quantity_needed"), rs.getString("location"), rs.getString("status"));
    }
}
