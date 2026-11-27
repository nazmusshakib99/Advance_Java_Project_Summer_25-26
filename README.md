Disaster Relief Coordination and Resource Management System

A role-based REST API for coordinating disaster relief. Citizens report emergencies and find shelters, relief coordinators manage disasters, resources and volunteers, and administrators manage users, organizations, audit logs and reports.

Stack: Java 26 · Spring Boot 4.1 · Spring Security (HTTP Basic + BCrypt) · Spring JDBC · Bean Validation · Spring AOP · MySQL · Maven

Features
Role	Capabilities
Citizen	Register and log in, update own profile, submit/track/cancel own emergency requests, view active shelters and disasters
Relief Coordinator	Manage disasters, emergency and relief requests, resource inventory, resource allocations (stock is deducted automatically) and volunteer tasks
Administrator	Manage users of any role, roles, organizations and disaster categories; view the activity log; generate summary reports

Every service call is recorded in the system_activities table by an AOP aspect. Phone numbers are checked against a custom Bangladesh format (01XXXXXXXXX or +8801XXXXXXXXX).

Project Structure
database/disaster_relief.sql        # Schema, seed data, default accounts
src/main/java/com/data/disaster_relief/
├── Api/          # REST controllers (Citizen, ReliefCoordinator, Administrator)
├── Auth/         # SecurityConfig
├── Domain/       # Models and custom validators
├── Logging/      # LoggingAspect (audit log)
├── Repository/   # JdbcTemplate repositories and RowMappers
└── Service/      # Business logic per role
src/main/resources/application.properties
