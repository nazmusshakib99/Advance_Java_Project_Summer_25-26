package com.data.disaster_relief.Domain;

import java.time.LocalDateTime;

public class SystemActivity {
    private Integer id;
    private String username;
    private String action;
    private LocalDateTime createdAt;

    public SystemActivity() { }

    public SystemActivity(Integer id, String username, String action, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.action = action;
        this.createdAt = createdAt;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
