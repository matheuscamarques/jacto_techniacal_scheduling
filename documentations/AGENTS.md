# Agents

This document describes the different agents (microservices) that make up the application.

## Authentication Agent (`auth_service`)

The Authentication Agent is responsible for managing user authentication and authorization.

### Responsibilities

- Register new users.
- Authenticate existing users and issue JWT tokens.
- Validate JWT tokens to protect endpoints.

### API Endpoints

- `POST /user/register`: Registers a new user.
- `POST /user/login`: Authenticates a user and returns a JWT token.

## User Agent (`user_service`)

The User Agent is responsible for managing user data.

### Responsibilities

- Create, read, update, and delete (CRUD) users.
- Manage different user roles (admin, technician, client).
- Provide endpoints for role-specific operations.

### API Endpoints

#### Admin Endpoints (`/admins`)

- `POST /admins`: Creates a new admin.
- `GET /admins`: Lists all admins.
- `GET /admins/{id}`: Gets an admin by ID.
- `POST /admins/technicians`: Creates a new technician.
- `POST /admins/clients`: Creates a new client.

#### Client Endpoints (`/users/clients`)

- `GET /users/clients`: Lists all clients.
- `GET /users/clients/{id}`: Gets a client by ID.
- `POST /users/clients`: Creates a new client (accessible to admins and technicians).
- `PUT /users/clients/{id}`: Updates a client (accessible to admins).
- `DELETE /users/clients/{id}`: Deletes a client (accessible to admins).

#### Technician Endpoints (`/technicians`)

- `GET /technicians`: Lists all technicians.
- `GET /technicians/{id}`: Gets a technician by ID.
- `POST /technicians`: Creates a new technician (accessible to admins).
- `PUT /technicians/{id}`: Updates a technician (accessible to admins).
- `DELETE /technicians/{id}`: Deletes a technician (accessible to admins).

## Discovery Agent (`discovery_service`)

The Discovery Agent is a Eureka server that provides service registration and discovery for all microservices in the system.

### Responsibilities

- Allow microservices to register themselves with the network.
- Allow microservices to discover the locations of other microservices.

## API Gateway Agent (`api_gateway`)

The API Gateway Agent provides a single entry point for all clients.

### Responsibilities

- Route incoming requests to the appropriate microservice.
- Aggregate Swagger documentation from all microservices.
- Provide a centralized location for cross-cutting concerns like security and logging.

### Routes

- `/auth/**`: Routes to the `auth-service`.
- `/users/**`: Routes to the `user-service`.

## Configuration Agent (`config_server`)

The Configuration Agent is a Spring Cloud Config Server that provides centralized configuration for all microservices.

### Responsibilities

- Provide configuration properties to all microservices from a central location.
- Load configuration from a local directory (`config-repo`).

## Notification Agent (`notification_service`)

The Notification Agent is responsible for sending various types of notifications to users.

### Responsibilities

- Consume events from Apache Kafka (e.g., `appointment.reminder`).
- Implement logic for sending notifications via different channels (e-mail, push notifications, etc.).

### API Endpoints

- No direct API endpoints for external consumption. This service primarily consumes Kafka events.
