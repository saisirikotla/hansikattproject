# Smart Parking Management System — Backend

Spring Boot REST API with JWT authentication.

## Tech Stack
- Java 17
- Spring Boot 3.2.2
- Spring Security + JWT
- Spring Data JPA + Hibernate
- H2 (dev) / MySQL (production)
- Lombok

## Quick Start

```bash
mvn spring-boot:run
```
Server starts at: http://localhost:8080
H2 Console: http://localhost:8080/h2-console

## Default Credentials
| Role  | Username | Password  |
|-------|----------|-----------|
| Admin | admin    | admin123  |
| User  | user1    | user123   |

## API Endpoints

### Auth
| Method | Endpoint             | Description     |
|--------|----------------------|-----------------|
| POST   | /api/auth/login      | Login           |
| POST   | /api/auth/register   | Register        |

### Parking Slots
| Method | Endpoint                      | Role  |
|--------|-------------------------------|-------|
| GET    | /api/slots                    | Any   |
| GET    | /api/slots/available          | Any   |
| GET    | /api/slots/stats              | Any   |
| POST   | /api/slots                    | Admin |
| PUT    | /api/slots/{id}               | Admin |
| PATCH  | /api/slots/{id}/status        | Admin |
| DELETE | /api/slots/{id}               | Admin |

### Bookings
| Method | Endpoint                       | Role  |
|--------|--------------------------------|-------|
| POST   | /api/bookings                  | User  |
| GET    | /api/bookings/my               | User  |
| GET    | /api/bookings                  | Admin |
| PATCH  | /api/bookings/{id}/checkin     | Any   |
| PATCH  | /api/bookings/{id}/checkout    | Any   |
| PATCH  | /api/bookings/{id}/cancel      | Any   |

### Vehicles
| Method | Endpoint          | Role |
|--------|-------------------|------|
| GET    | /api/vehicles/my  | User |
| POST   | /api/vehicles     | User |
| DELETE | /api/vehicles/{id}| User |

### Admin
| Method | Endpoint             | Role  |
|--------|----------------------|-------|
| GET    | /api/admin/dashboard | Admin |

## Switch to MySQL
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smart_parking
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
```
