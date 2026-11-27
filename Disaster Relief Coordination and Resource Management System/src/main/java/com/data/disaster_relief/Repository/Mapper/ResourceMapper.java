package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.Resource;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResourceMapper implements RowMapper<Resource> {
    @Override
    public Resource mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Resource(rs.getInt("id"), rs.getString("name"), rs.getString("type"),
                rs.getInt("quantity_available"), rs.getString("unit"), rs.getString("status"));
    }
}
