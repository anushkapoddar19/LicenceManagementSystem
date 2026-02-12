# License Management System - Java 17 Implementation

## Project Overview

This is a comprehensive Java 17 Spring Boot application implementing the License Management System API as specified in the OpenAPI specification. The project uses modern Java 17 features including records, pattern matching, and text blocks.

## Java 17 Features Used

1. **Records** - All DTOs (Data Transfer Objects) are implemented as Java records, providing immutable data classes with automatic equals, hashCode, and toString methods
2. **Text Blocks** - Used in SQL queries and configuration
3. **Pattern Matching** - Used in switch expressions and type checking
4. **Sealed Classes** - Can be extended for future use cases
5. **Modern Stream API** - Leveraging Java 17 stream improvements

## Project Structure

```
src/main/java/org/lms/
├── entity/              # JPA Entity classes
│   ├── User.java
│   ├── Customer.java
│   ├── SubscriptionPack.java
│   ├── Subscription.java
│   └── SdkApiKey.java
├── dto/
│   ├── request/         # Request DTOs (Java Records)
│   └── response/        # Response DTOs (Java Records)
├── repository/          # Spring Data JPA Repositories
├── service/             # Business Logic Layer
│   ├── AuthService.java
│   ├── CustomerService.java
│   ├── SubscriptionPackService.java
│   ├── SubscriptionService.java
│   └── DashboardService.java
├── controller/          # REST Controllers
│   ├── AuthController.java
│   ├── AdminController.java
│   ├── CustomerController.java
│   └── SdkController.java
├── security/            # Security Configuration
│   ├── SecurityConfig.java
│   ├── JwtAuthenticationFilter.java
│   ├── ApiKeyAuthenticationFilter.java
│   └── UserDetailsServiceImpl.java
├── exception/           # Exception Handling
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   ├── BadRequestException.java
│   └── UnauthorizedException.java
└── util/               # Utility Classes
    ├── JwtUtil.java
    ├── PasswordUtil.java
    └── ApiKeyGenerator.java
```

## Key Features

### Authentication & Authorization
- **JWT Authentication** - For frontend API access
- **API Key Authentication** - For SDK access
- **Role-based Access Control** - Admin and Customer roles
- **Password Hashing** - Using BCrypt

### API Endpoints

#### Frontend APIs (JWT Required)
- `/api/admin/login` - Admin authentication
- `/api/customer/login` - Customer authentication
- `/api/customer/signup` - Customer registration
- `/api/v1/admin/**` - Admin management endpoints
- `/api/v1/customer/**` - Customer self-service endpoints

#### SDK APIs (API Key Required)
- `/sdk/auth/login` - SDK authentication
- `/sdk/v1/subscription` - Subscription management for SDK

### Database Schema
- **Users** - Authentication and authorization
- **Customers** - Customer profiles with soft delete
- **SubscriptionPacks** - Subscription plans with soft delete
- **Subscriptions** - Subscription lifecycle management
- **SdkApiKeys** - API key management for SDK access

## Configuration

### application.properties
- Database: MySQL configuration
- JWT: Secret key and expiration settings
- JPA: Hibernate configuration with auto-update
- CORS: Configured for development (update for production)

### Security
- JWT tokens with configurable expiration
- API keys for SDK authentication
- Role-based endpoint protection
- CORS configuration

## Dependencies

- Spring Boot 4.0.1
- Spring Data JPA
- Spring Security
- MySQL Connector
- JWT (jjwt 0.12.3)
- Lombok
- Validation

## Setup Instructions

1. **Database Setup**
   - Create MySQL database: `licence_management`
   - Update `application.properties` with your database credentials

2. **Configuration**
   - Update JWT secret in `application.properties`
   - Configure CORS origins for production

3. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access API**
   - Development: `http://localhost:8080`
   - Production: Configure in `application.properties`

## API Documentation

The complete API specification is available in `openapi.yaml`. You can:
- Import into Swagger UI for interactive documentation
- Generate client SDKs using OpenAPI Generator
- Use for API testing with Postman or Insomnia

## Business Rules Implemented

1. **Single Active Subscription** - One customer can have only one active subscription at a time
2. **Subscription Lifecycle** - Requested → Approved → Active → Inactive/Expired
3. **Soft Delete** - Customers and subscription packs use soft delete
4. **Role-based Access** - Admin has full access, customers can only access their own data
5. **SDK Isolation** - SDK clients can only access their own subscription data

## Next Steps

1. Add unit and integration tests
2. Implement payment processing (for revenue calculation)
3. Add audit logging
4. Implement rate limiting
5. Add email notifications
6. Set up CI/CD pipeline
7. Add monitoring and logging (e.g., Spring Boot Actuator)

## Notes

- All DTOs use Java 17 records for immutability and conciseness
- Services use `@Transactional` for data consistency
- Global exception handler provides consistent error responses
- Security filters handle both JWT and API key authentication
- Repository methods use custom queries for complex filtering
