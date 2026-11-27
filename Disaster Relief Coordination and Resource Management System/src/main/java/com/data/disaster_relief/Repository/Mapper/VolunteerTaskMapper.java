package com.data.disaster_relief.Repository.Mapper;

import com.data.disaster_relief.Domain.VolunteerTask;
import org.springframework.jdbc.core.RowMapper;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VolunteerTaskMapper implements RowMapper<VolunteerTask> {
    @Override
    public VolunteerTask mapRow(ResultSet rs, int rowNum) throws SQLException {
        Date dueDate = rs.getDate("due_date");
        return new VolunteerTask(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
                rs.getString("volunteer_name"), rs.getString("volunteer_contact"),
                dueDate == null ? null : dueDate.toLocalDate(), rs.getString("status"));
    }
}
