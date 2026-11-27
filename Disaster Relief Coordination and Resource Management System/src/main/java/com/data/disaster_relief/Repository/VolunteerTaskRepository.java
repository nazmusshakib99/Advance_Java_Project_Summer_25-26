package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.VolunteerTask;
import com.data.disaster_relief.Repository.Mapper.VolunteerTaskMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class VolunteerTaskRepository {
    private final JdbcTemplate jdbcTemplate;
    public VolunteerTaskRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, title, description, volunteer_name, volunteer_contact, due_date, status FROM volunteer_tasks ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, title, description, volunteer_name, volunteer_contact, due_date, status FROM volunteer_tasks WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO volunteer_tasks (title, description, volunteer_name, volunteer_contact, due_date, status) VALUES (?, ?, ?, ?, ?, 'ASSIGNED')";
    private static final String UPDATE_ONE = "UPDATE volunteer_tasks SET title = ?, description = ?, volunteer_name = ?, volunteer_contact = ?, due_date = ?, status = ? WHERE id = ?";

    public List<VolunteerTask> findAll() { return jdbcTemplate.query(GET_ALL, new VolunteerTaskMapper()); }
    public VolunteerTask findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new VolunteerTaskMapper(), id); }

    public int save(VolunteerTask task) {
        return jdbcTemplate.update(INSERT_ONE, task.getTitle(), task.getDescription(), task.getVolunteerName(),
                task.getVolunteerContact(), task.getDueDate() == null ? null : Date.valueOf(task.getDueDate()));
    }


    public int update(VolunteerTask task, int id) {
        return jdbcTemplate.update(UPDATE_ONE, task.getTitle(), task.getDescription(), task.getVolunteerName(),
                task.getVolunteerContact(), task.getDueDate() == null ? null : Date.valueOf(task.getDueDate()),
                task.getStatus(), id);
    }
}
