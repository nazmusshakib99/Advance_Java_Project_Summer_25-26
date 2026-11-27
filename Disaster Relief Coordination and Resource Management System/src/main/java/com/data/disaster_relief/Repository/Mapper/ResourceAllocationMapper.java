package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.ResourceAllocation;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResourceAllocationMapper implements RowMapper<ResourceAllocation> {
    @Override
    public ResourceAllocation mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new ResourceAllocation(rs.getInt("id"), rs.getInt("resource_id"), rs.getInt("allocated_quantity"),
                rs.getString("target_type"), rs.getString("target_reference"), rs.getString("status"));
    }
}
