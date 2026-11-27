CREATE DATABASE IF NOT EXISTS disaster_relief;
USE disaster_relief;

CREATE TABLE IF NOT EXISTS roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE
);

INSERT IGNORE INTO roles (id, name) VALUES (1, 'CITIZEN');
INSERT IGNORE INTO roles (id, name) VALUES (2, 'RELIEF_COORDINATOR');
INSERT IGNORE INTO roles (id, name) VALUES (3, 'ADMINISTRATOR');

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    address VARCHAR(255) NOT NULL,
    role_id INT NOT NULL,
    CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS authorities (
    username VARCHAR(150) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authority_user FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE,
    UNIQUE (username, authority)
);

CREATE TABLE IF NOT EXISTS disasters (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(100) NOT NULL,
    description VARCHAR(1000),
    affected_area VARCHAR(255),
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS shelters (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    location VARCHAR(255) NOT NULL,
    capacity INT NOT NULL,
    available_spaces INT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS emergency_requests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    citizen_id INT NOT NULL,
    disaster_id INT NOT NULL,
    emergency_type VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_emergency_citizen FOREIGN KEY (citizen_id) REFERENCES users(id),
    CONSTRAINT fk_emergency_disaster FOREIGN KEY (disaster_id) REFERENCES disasters(id)
);

INSERT INTO disasters (name, category, description, affected_area, status)
SELECT 'Sample Flood', 'FLOOD', 'Sample flood disaster for testing.', 'Cumilla', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM disasters WHERE name = 'Sample Flood');

INSERT INTO shelters (name, location, capacity, available_spaces, status)
SELECT 'Community Relief Shelter', 'Cumilla Sadar', 500, 500, 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM shelters WHERE name = 'Community Relief Shelter');

-- ==============================================================
-- RELIEF COORDINATOR AND ADMINISTRATOR ROLE SUPPORT
-- ==============================================================

CREATE TABLE IF NOT EXISTS relief_requests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    citizen_id INT NOT NULL,
    disaster_id INT,
    request_type VARCHAR(100) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    quantity_needed INT NOT NULL,
    location VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_relief_request_citizen FOREIGN KEY (citizen_id) REFERENCES users(id),
    CONSTRAINT fk_relief_request_disaster FOREIGN KEY (disaster_id) REFERENCES disasters(id)
);

CREATE TABLE IF NOT EXISTS resources (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    type VARCHAR(100) NOT NULL,
    quantity_available INT NOT NULL DEFAULT 0,
    unit VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE'
);

CREATE TABLE IF NOT EXISTS resource_allocations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    resource_id INT NOT NULL,
    allocated_quantity INT NOT NULL,
    target_type VARCHAR(30) NOT NULL,
    target_reference VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ALLOCATED',
    allocated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_allocation_resource FOREIGN KEY (resource_id) REFERENCES resources(id)
);

CREATE TABLE IF NOT EXISTS volunteer_tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    volunteer_name VARCHAR(100) NOT NULL,
    volunteer_contact VARCHAR(50) NOT NULL,
    due_date DATE,
    status VARCHAR(30) NOT NULL DEFAULT 'ASSIGNED'
);

CREATE TABLE IF NOT EXISTS organizations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    type VARCHAR(100),
    contact_person VARCHAR(100),
    email VARCHAR(150),
    phone VARCHAR(30),
    address VARCHAR(255),
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS disaster_categories (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS system_activities (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(150) NOT NULL,
    action VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS reports (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    type VARCHAR(100) NOT NULL,
    generated_by VARCHAR(150) NOT NULL,
    summary VARCHAR(2000) NOT NULL,
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Seed accounts so the new roles can log in immediately (change these passwords after first login).
-- Administrator  -> username: admin@disaster-relief.com     / password: Admin@123
-- Relief Coord.  -> username: coordinator@disaster-relief.com / password: Coordinator@123
INSERT INTO users (username, name, email, phone, password, address, role_id, enabled)
SELECT 'admin@disaster-relief.com', 'System Administrator', 'admin@disaster-relief.com', '+8801700000000',
       '$2a$10$wfpjxAWCGCByLwXCZMUkCebQo2B/iTj6hQpTXRTsO2ozEaO53Ur4y', 'Head Office, Dhaka',
       (SELECT id FROM roles WHERE name = 'ADMINISTRATOR'), TRUE
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin@disaster-relief.com');

INSERT IGNORE INTO authorities (username, authority)
VALUES ('admin@disaster-relief.com', 'ROLE_ADMINISTRATOR');

INSERT INTO users (username, name, email, phone, password, address, role_id, enabled)
SELECT 'coordinator@disaster-relief.com', 'Relief Coordinator', 'coordinator@disaster-relief.com', '+8801700000001',
       '$2a$10$joQsbko6Z3ei38i4Hh.HzehHDUAZCPV/6iXBMcNKjn85sE15SUge6', 'Relief Office, Cumilla',
       (SELECT id FROM roles WHERE name = 'RELIEF_COORDINATOR'), TRUE
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'coordinator@disaster-relief.com');

INSERT IGNORE INTO authorities (username, authority)
VALUES ('coordinator@disaster-relief.com', 'ROLE_RELIEF_COORDINATOR');
