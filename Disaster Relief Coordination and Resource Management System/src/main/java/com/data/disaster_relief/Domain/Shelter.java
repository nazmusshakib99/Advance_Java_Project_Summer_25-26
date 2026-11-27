package com.data.disaster_relief.Domain;

public class Shelter {
    private Integer id;
    private String name;
    private String location;
    private Integer capacity;
    private Integer availableSpaces;
    private String status;

    public Shelter() { }
    public Shelter(Integer id, String name, String location, Integer capacity, Integer availableSpaces, String status) {
        this.id = id; this.name = name; this.location = location; this.capacity = capacity;
        this.availableSpaces = availableSpaces; this.status = status;
    }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getAvailableSpaces() { return availableSpaces; }
    public void setAvailableSpaces(Integer availableSpaces) { this.availableSpaces = availableSpaces; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

