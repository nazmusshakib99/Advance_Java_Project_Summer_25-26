package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.ManagedUser;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ManagedUserMapper implements RowMapper<ManagedUser> {
    @Override
    public ManagedUser mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new ManagedUser(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("phone"), null, rs.getString("address"),
                rs.getString("role_name"), rs.getBoolean("enabled"));
    }
}
