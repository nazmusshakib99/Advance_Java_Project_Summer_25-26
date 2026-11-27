package com.data.disaster_relief.Repository;

import com.data.disaster_relief.Domain.ResourceAllocation;
import com.data.disaster_relief.Repository.Mapper.ResourceAllocationMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceAllocationRepository {
    private final JdbcTemplate jdbcTemplate;
    public ResourceAllocationRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    private static final String GET_ALL = "SELECT id, resource_id, allocated_quantity, target_type, target_reference, status FROM resource_allocations ORDER BY id DESC";
    private static final String GET_ONE = "SELECT id, resource_id, allocated_quantity, target_type, target_reference, status FROM resource_allocations WHERE id = ?";
    private static final String INSERT_ONE = "INSERT INTO resource_allocations (resource_id, allocated_quantity, target_type, target_reference, status) VALUES (?, ?, ?, ?, 'ALLOCATED')";
    private static final String UPDATE_ONE = "UPDATE resource_allocations SET resource_id = ?, allocated_quantity = ?, target_type = ?, target_reference = ?, status = ? WHERE id = ?";
    private static final String DELETE_ONE = "DELETE FROM resource_allocations WHERE id = ?";
    private static final String DECREASE_RESOURCE_QUANTITY = "UPDATE resources SET quantity_available = quantity_available - ? WHERE id = ? AND quantity_available >= ?";

    public List<ResourceAllocation> findAll() { return jdbcTemplate.query(GET_ALL, new ResourceAllocationMapper()); }
    public ResourceAllocation findById(int id) { return jdbcTemplate.queryForObject(GET_ONE, new ResourceAllocationMapper(), id); }

    public int save(ResourceAllocation allocation) {
        return jdbcTemplate.update(INSERT_ONE, allocation.getResourceId(), allocation.getAllocatedQuantity(),
                allocation.getTargetType(), allocation.getTargetReference());
    }

    public int update(ResourceAllocation allocation, int id) {
        return jdbcTemplate.update(UPDATE_ONE, allocation.getResourceId(), allocation.getAllocatedQuantity(),
                allocation.getTargetType(), allocation.getTargetReference(), allocation.getStatus(), id);
    }

    public int delete(int id) { return jdbcTemplate.update(DELETE_ONE, id); }

    // Reduces the resource's available quantity when stock is allocated out.
    public int decreaseResourceQuantity(int resourceId, int quantity) {
        return jdbcTemplate.update(DECREASE_RESOURCE_QUANTITY, quantity, resourceId, quantity);
    }
}
