# Jurassic Jewels Server Documentation

## Overview

This is the backend server for the Jurassic Jewels booking system, built with Spring Boot and Kotlin. The server provides RESTful APIs for user authentication, booking management, payment processing, and admin functionality.

## Technology Stack

- **Framework**: Spring Boot 3.x
- **Language**: Kotlin
- **Database**: MySQL/PostgreSQL (JPA/Hibernate)
- **Security**: Spring Security with JWT
- **Build Tool**: Gradle
- **Payment Integration**: Stripe API
- **Documentation**: OpenAPI/Swagger

## Project Structure

```
server/
├── src/main/kotlin/org/jurassic/server/
│   ├── ServerApplication.kt          # Main application class
│   ├── config/                       # Configuration classes
│   │   ├── SecurityConfig.kt         # Security configuration
│   │   ├── DataInitializer.kt        # Database initialization
│   │   └── QuickBooksConfig.kt       # QuickBooks integration
│   ├── controller/                   # REST controllers
│   │   ├── AuthController.kt         # Authentication endpoints
│   │   ├── BookingController.kt      # Booking management
│   │   ├── PaymentController.kt      # Payment processing
│   │   └── AdminController.kt        # Admin functionality
│   ├── service/                      # Business logic
│   │   ├── AuthService.kt            # Authentication logic
│   │   ├── BookingService.kt         # Booking operations
│   │   ├── PaymentService.kt         # Payment processing
│   │   └── AdminService.kt           # Admin operations
│   ├── repository/                   # Data access layer
│   │   ├── UserRepository.kt         # User data operations
│   │   └── BookingRepository.kt      # Booking data operations
│   ├── entity/                       # Database entities
│   │   ├── User.kt                   # User entity
│   │   └── Booking.kt                # Booking entity
│   ├── dto/                          # Data transfer objects
│   │   ├── AdminUserDto.kt           # Admin user data
│   │   └── AdminBookingDto.kt        # Admin booking data
│   ├── security/                     # Security components
│   │   ├── JwtTokenProvider.kt       # JWT token handling
│   │   ├── JwtAuthenticationFilter.kt # JWT authentication filter
│   │   └── CustomUserDetails.kt      # Custom user details
│   └── exception/                    # Exception handling
├── build.gradle.kts                  # Gradle build configuration
└── src/main/resources/
    └── application.properties        # Application configuration
```

## API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/test` - Test authentication

### Bookings
- `GET /api/bookings/user/me` - Get user's bookings
- `GET /api/bookings/{id}` - Get specific booking
- `POST /api/bookings/payment` - Create booking with payment (reCAPTCHA enforced when enabled)
- `PATCH /api/bookings/{id}/status` - Update booking status
- `DELETE /api/bookings/{id}` - Delete booking

### Payments
- `POST /api/payments` - Create payment (reCAPTCHA enforced when enabled)
- `GET /api/payments/{id}` - Get payment details

### Admin (Admin role required)
- `GET /api/admin/dashboard` - Get dashboard statistics
- `GET /api/admin/users` - Get all users
- `PUT /api/admin/users/{id}/status` - Update user status
- `GET /api/admin/bookings` - Get all bookings
- `PUT /api/admin/bookings/{id}/status` - Update booking status

## Security Configuration

### JWT Authentication
- JWT tokens are used for stateless authentication
- Tokens contain user ID, username, and role information
- Token expiration is configurable
- Refresh token mechanism available

### Role-Based Access Control
- **USER**: Can access booking and payment endpoints
- **ADMIN**: Can access all endpoints including admin functionality

### CORS Configuration
- Configured to allow cross-origin requests
- All origins allowed for development
- Credentials and headers properly configured

## Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    phone_number VARCHAR(20) NOT NULL,
    role ENUM('USER', 'ADMIN') DEFAULT 'USER',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL
);
```

### Bookings Table
```sql
CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    selected_date DATE NOT NULL,
    number_of_guests INT NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address_line1 VARCHAR(255) NOT NULL,
    address_line2 VARCHAR(255),
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    country VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    deposit_amount DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    payment_id VARCHAR(255),
    confirmation_number VARCHAR(255) UNIQUE,
    status ENUM('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

## Default Users

The application automatically creates default users on startup:

### Admin User
- **Username**: `admin`
- **Password**: `admin123`
- **Email**: `admin@jurassicjewels.com`
- **Role**: `ADMIN`

### Test User
- **Username**: `testuser`
- **Password**: `test123`
- **Email**: `test@jurassicjewels.com`
- **Role**: `USER`

## Configuration

### Application Properties
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/jurassic_jewels
spring.datasource.username=your_username
spring.datasource.password=your_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT Configuration
jwt.secret=your_jwt_secret_key
jwt.expiration=86400000

# Server Configuration
server.port=8080

# reCAPTCHA (Google v3)
recaptcha.enabled=true
recaptcha.secret-key=${RECAPTCHA_SECRET_KEY}
recaptcha.minimum-score=0.5
```

## Setup and Installation

### Prerequisites
- Java 17 or higher
- MySQL/PostgreSQL database
- Gradle 7.x or higher

### Installation Steps
1. Clone the repository
2. Configure database connection in `application.properties`
3. Set up JWT secret key
4. Configure Stripe API keys (if using payments)
5. Run the application:
   ```bash
   ./gradlew bootRun
   ```

### Database Setup
1. Create database: `CREATE DATABASE jurassic_jewels;`
2. Run the application - tables will be created automatically
3. Default users will be created on first startup

## Admin Dashboard Features

### Dashboard Overview
- Total users count
- Active users count
- Total bookings count
- Bookings by status (pending, confirmed, completed, cancelled)

### User Management
- View all registered users
- Search users by name, email, or username
- Toggle user account status (active/inactive)
- View user booking count

### Booking Management
- View all bookings in the system
- Search bookings by customer details
- Filter bookings by status
- Update booking status
- View payment and confirmation details

## Payment Integration

### Stripe Integration
- Secure payment processing
- Support for multiple payment methods
- Automatic confirmation number generation
- Payment status tracking

### Payment Flow
## Analytics (GA4 / Firebase)

Backend can send GA4 Measurement Protocol events:

Configuration (properties):

```
ga4.enabled=${GA4_ENABLED:false}
ga4.measurement-id=${GA4_MEASUREMENT_ID:}
ga4.api-secret=${GA4_API_SECRET:}
```

How it works:
- `AnalyticsService` posts to GA4 Measurement Protocol.
- `PaymentController` and `BookingController` emit a `purchase` on success. They look for `ga_client_id` (or `client_id`) in the request metadata to associate with the same user/device where possible.
- Calls are best‑effort and non‑blocking.

Custom usage:
- Inject `AnalyticsService` and call `sendEvent(name, params)` or `sendPurchase(...)`.

1. User creates booking
2. Payment is processed through Stripe
3. Booking is confirmed with payment ID
4. Confirmation number is generated
5. User receives confirmation

## Error Handling

### Global Exception Handler
- Centralized error handling
- Consistent error response format
- Proper HTTP status codes
- Detailed error messages for debugging

### Common Error Responses
```json
{
  "timestamp": "2024-01-01T12:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/bookings"
}
```

## Testing

### Unit Tests
- Service layer testing
- Repository layer testing
- Security configuration testing

### Integration Tests
- API endpoint testing
- Database integration testing
- Payment flow testing

### Running Tests
```bash
./gradlew test
```

## Deployment

### Production Configuration
1. Update database configuration for production
2. Set secure JWT secret
3. Configure CORS for production domains
4. Set up SSL/TLS certificates
5. Configure logging levels

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## Monitoring and Logging

### Logging Configuration
- Structured logging with JSON format
- Different log levels for different environments
- Request/response logging for debugging

### Health Checks
- Database connectivity check
- Payment service health check
- Application status endpoint

## Security Best Practices

1. **Password Security**: BCrypt encryption for passwords
2. **JWT Security**: Secure token generation and validation
3. **Input Validation**: Comprehensive input validation
4. **SQL Injection Prevention**: JPA/Hibernate ORM
5. **CORS Configuration**: Proper cross-origin setup
6. **Role-Based Access**: Fine-grained permission control

## Troubleshooting

### Common Issues

1. **Database Connection Issues**
   - Check database credentials
   - Verify database is running
   - Check network connectivity

2. **JWT Token Issues**
   - Verify JWT secret is configured
   - Check token expiration settings
   - Validate token format

3. **Payment Integration Issues**
   - Verify Stripe API keys
   - Check webhook configuration
   - Validate payment data format

### Debug Mode
Enable debug logging by setting:
```properties
logging.level.org.jurassic.server=DEBUG
```

## Support

For technical support or questions:
1. Check the application logs
2. Review the error messages
3. Verify configuration settings
4. Contact the development team

## Version History

- **v1.0.0**: Initial release with basic booking functionality
- **v1.1.0**: Added admin dashboard
- **v1.2.0**: Enhanced payment integration
- **v1.3.0**: Improved security and error handling
