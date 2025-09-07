# Movie Ticket Booking System

A Spring Boot application for movie ticket booking with JWT authentication.

## Fixed Issues

### 1. JWT Dependencies
- Added missing JWT dependencies to `pom.xml`:
  - `jjwt-api` (0.12.3)
  - `jjwt-impl` (0.12.3) 
  - `jjwt-jackson` (0.12.3)
  - `spring-boot-starter-data-jdbc`

### 2. JWT Implementation
- Updated `JWTUtil.java` to use the latest JWT API methods:
  - Fixed deprecated `setSubject()` → `subject()`
  - Fixed deprecated `setIssuedAt()` → `issuedAt()`
  - Fixed deprecated `setExpiration()` → `expiration()`
  - Fixed deprecated `setSigningKey()` → `verifyWith()`
  - Fixed deprecated `parseClaimsJws()` → `parseSignedClaims()`
  - Changed `Key` to `SecretKey` for proper type compatibility

### 3. DAO Exception Handling
- Added proper exception handling to all DAO classes:
  - `UserDao.java` - Added try-catch blocks and proper error messages
  - `BookingDao.java` - Added exception handling for booking operations
  - `MovieDao.java` - Added exception handling for movie queries
  - `SeatDao.java` - Added exception handling for seat operations
  - `TheatreDao.java` - Added exception handling for theatre queries

### 4. Security Configuration
- Enhanced `SecurityConfig.java`:
  - Added `@EnableWebSecurity` annotation
  - Added `PasswordEncoder` bean for password hashing
  - Configured stateless session management
  - Added proper JWT filter integration
  - Configured public endpoints for authentication and browsing

### 5. Database Configuration
- Created `DatabaseConfig.java` for JdbcTemplate configuration
- Added proper DataSource configuration

### 6. Authentication Controller
- Created `AuthController.java` with:
  - User registration endpoint (`/auth/register`)
  - User login endpoint (`/auth/login`)
  - JWT token generation
  - Password encoding/verification

### 7. Database Schema
- Created `schema.sql` with:
  - Complete database schema
  - Sample data for testing
  - Proper foreign key relationships

## API Endpoints

### Authentication
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Login and get JWT token

### Public Endpoints (No Authentication Required)
- `GET /theatres/**` - Get theatre information
- `GET /movies/**` - Get movie information  
- `GET /seats/**` - Get seat information

### Protected Endpoints (JWT Token Required)
- `POST /bookings/**` - Create bookings
- Other booking-related operations

## Setup Instructions

1. **Database Setup:**
   ```sql
   -- Run the schema.sql file in your MySQL database
   mysql -u root -p < src/main/resources/schema.sql
   ```

2. **Update Database Configuration:**
   - Update `application.properties` with your database credentials
   - Update `DatabaseConfig.java` if needed

3. **Run the Application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Test the API:**
   ```bash
   # Register a user
   curl -X POST http://localhost:8080/auth/register \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser","password":"password123","role":"USER"}'

   # Login
   curl -X POST http://localhost:8080/auth/login \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser","password":"password123"}'

   # Use the token in subsequent requests
   curl -X GET http://localhost:8080/theatres \
     -H "Authorization: Bearer YOUR_JWT_TOKEN"
   ```

## Dependencies

- Spring Boot 3.5.5
- Spring Security
- Spring Data JDBC
- MySQL Connector
- JWT (jjwt 0.12.3)
- BCrypt for password encoding

## Features

- JWT-based authentication
- Password encryption
- Movie theatre management
- Seat booking system
- User registration and login
- RESTful API design
- Exception handling
- Database integration
