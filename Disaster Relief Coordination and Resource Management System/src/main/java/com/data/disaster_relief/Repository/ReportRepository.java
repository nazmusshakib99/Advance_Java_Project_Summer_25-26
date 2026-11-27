package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.Report;
import com.data.disaster_relief.Repository.Mapper.ReportMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReportRepository {
    private final JdbcTemplate jdbcTemplate;
    public ReportRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, title, type, generated_by, summary, generated_at FROM reports ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, title, type, generated_by, summary, generated_at FROM reports WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO reports (title, type, generated_by, summary) VALUES (?, ?, ?, ?)";

    // Administrator - Generate Reports (Create/Read only).
    public List<Report> findAll() { return jdbcTemplate.query(GET_ALL, new ReportMapper()); }
    public Report findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new ReportMapper(), id); }
    public int save(Report report) { return jdbcTemplate.update(INSERT_ONE, report.getTitle(), report.getType(), report.getGeneratedBy(), report.getSummary()); }
}
