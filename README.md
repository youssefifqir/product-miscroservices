# Microservices Architecture - Product Management System

A complete microservices-based application demonstrating enterprise architecture patterns including service discovery, API gateway, load balancing, circuit breakers, distributed tracing, and centralized configuration.

---

## Table of Contents

- [Architecture Overview](#architecture-overview)
- [Services](#services)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Testing](#testing)
- [API Documentation](#api-documentation)
- [Features Demonstrated](#features-demonstrated)
- [Project Structure](#project-structure)
- [Troubleshooting](#troubleshooting)

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                      Client Application                          │
│                      (REST Client)                               │
└───────────────────────────────┬─────────────────────────────────┘
                                │
                                │ HTTP Request with headers:
                                │ - username
                                │ - password  
                                │ - role
                                │
                    ┌───────────▼───────────┐
                    │   Edge Server         │
                    │   (API Gateway)       │
                    │   Port: 8765          │
                    │                       │
                    │ - Pre-filter (Auth)   │
                    │ - Routing             │
                    │ - Load Balancing      │
                    │ - Post-filter (Log)   │
                    └───┬───────────────┬───┘
                        │               │
            ┌───────────▼─────┐         │
            │  Authorization  │         │
            │  Service        │         │
            │  Port: 8089     │         │
            │                 │         │
            │ - Verify user   │         │
            │ - Check role    │         │
            │ - ADMIN/USER    │         │
            └─────────────────┘         │
                                        │
                                        │
                            ┌───────────▼───────────┐
                            │ Product Composite     │
                            │ Service               │
                            │ Ports: 8088,8098,8099 │
                            │                       │
                            │ - Aggregation layer   │
                            │ - Circuit Breaker     │
                            │ - Load Balancer       │
                            │ - Metrics (POST/PUT)  │
                            │ - Metrics (GET)       │
                            └───────────┬───────────┘
                                        │
                ┌───────────────────────┼───────────────────────┐
                │                       │                       │
        ┌───────▼────────┐      ┌──────▼──────┐      ┌────────▼────────┐
        │    Product     │      │   Review    │      │ Recommendation  │
        │    Service     │      │   Service   │      │    Service      │
        │ Ports: 8085,   │      │ Ports: 8086,│      │ Ports: 8087,    │
        │  8095, 8096    │      │  8186       │      │  8187           │
        │                │      │             │      │                 │
        │ - Manages      │      │ - Manages   │      │ - Manages       │
        │   products     │      │   reviews   │      │   recommend.    │
        │ - Multiple     │      │ - Multiple  │      │ - Multiple      │
        │   instances    │      │   instances │      │   instances     │
        └────────────────┘      └─────────────┘      └─────────────────┘

Infrastructure Services:
┌──────────────────┐  ┌──────────────────┐  ┌──────────────────────┐
│  Config Server   │  │  Eureka Server   │  │  Discovery Service   │
│  Port: 8888      │  │  Port: 8761      │  │  (Service Registry)  │
│                  │  │                  │  │                      │
│ - Central config │  │ - Service disc.  │  │ - Health monitoring  │
│ - Git backend    │  │ - Health check   │  │ - Load balancing     │
│ - Multi-profile  │  │ - Dashboard      │  │ - Service lookup     │
└──────────────────┘  └──────────────────┘  └──────────────────────┘

Monitoring & Tracing:
┌──────────────────┐  ┌──────────────────┐
│  Zipkin Server   │  │  Spring Actuator │
│  Port: 9411      │  │  /actuator/*     │
│                  │  │                  │
│ - Distributed    │  │ - Health checks  │
│   tracing        │  │ - Metrics        │
│ - Request flow   │  │ - Custom metrics │
│ - Performance    │  │ - Circuit status │
└──────────────────┘  └──────────────────┘

Data Storage:
┌──────────────────┐  ┌──────────────────┐
│  H2 Database     │  │  MySQL Database  │
│  (Development)   │  │  (Production)    │
│                  │  │                  │
│ - In-memory      │  │ - Port: 3308     │
│ - Auto-config    │  │ - Persistent     │
│ - Default profile│  │ - Prod profile   │
└──────────────────┘  └──────────────────┘
```

---

## Services

### Infrastructure Services

#### 1. Config Server (Port: 8888)
- Centralized configuration management
- Stores configuration in Git repository
- Supports different profiles (default, production)

#### 2. Eureka Server (Port: 8761)
- Service discovery and registration
- Health monitoring
- Dashboard: `http://localhost:8761`

#### 3. API Gateway (Port: 8765)
- Single entry point for all services
- Request routing
- Authentication filter
- Load balancing
- Pre/Post filters for logging

#### 4. Zipkin Server (Port: 9411)
- Distributed tracing
- Request flow visualization
- Performance monitoring
- Dashboard: `http://localhost:9411`

### Business Services

#### 5. Authorization Service (Port: 8089)
- User authentication
- Role-based access control
- Default users:
  - Admin: `admin/admin123` (ADMIN role)
  - User: `user/user123` (USER role)

#### 6. Product Composite Service (Ports: 8088, 8098, 8099)
- Aggregates data from Product, Review, and Recommendation services
- Implements Circuit Breaker pattern for resilience
- Multiple instances for high availability
- Main orchestration layer for product-related operations
- Endpoints:
  - `GET /api/v1/product-composite/{productId}`
  - `POST /api/v1/product-composite`
  - `DELETE /api/v1/product-composite/{productId}`

#### 7. Product Service (Ports: 8085, 8095, 8096)
- Manages product information
- Multiple instances for load balancing
- Endpoints:
  - `GET /api/v1/products/{id}`
  - `POST /api/v1/products`
  - `PUT /api/v1/products/{id}`
  - `DELETE /api/v1/products/{id}`

#### 8. Review Service (Ports: 8086, 8186)
- Manages product reviews
- Multiple instances for high availability
- Endpoints:
  - `GET /api/v1/reviews/product/{productId}`
  - `POST /api/v1/reviews`
  - `DELETE /api/v1/reviews/{id}`

#### 9. Recommendation Service (Ports: 8087, 8187)
- Manages product recommendations
- Multiple instances for load balancing
- Endpoints:
  - `GET /api/v1/recommendations/product/{productId}`
  - `POST /api/v1/recommendations`
  - `DELETE /api/v1/recommendations/{id}`

---

## Technologies Used

### Core Framework
- Spring Boot 3.5.7
- Spring Cloud 2024.0.0
- Java 21

### Spring Cloud Components
- Spring Cloud Config - Centralized configuration
- Spring Cloud Netflix Eureka - Service discovery
- Spring Cloud Gateway - API Gateway
- Spring Cloud OpenFeign - Declarative REST client
- Spring Cloud LoadBalancer - Client-side load balancing

### Resilience and Monitoring
- Resilience4j - Circuit breaker, retry, rate limiting
- Spring Cloud Sleuth - Distributed tracing
- Zipkin - Trace visualization
- Spring Boot Actuator - Health checks and metrics

### Data and Persistence
- Spring Data JPA - Data access layer
- H2 Database - In-memory database (development)
- MySQL - Production database (production profile)
- Hibernate - ORM framework

### Build and Development
- Maven - Build tool
- Lombok - Reduce boilerplate code
- Jakarta Validation - Bean validation

---

## Prerequisites

### Required Software
- JDK 21 or higher
- Maven 3.6+
- Git
- MySQL 8.0+ (for production profile)
- Docker (optional, for Zipkin and MySQL)

### Optional Tools
- IntelliJ IDEA or VS Code
- Postman or IntelliJ HTTP Client
- Docker Desktop

---

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/youssefifqir/product-miscroservices.git
cd product-tp-note
```

### 2. Start Infrastructure Services (In Order)

#### Step 1: Start Config Server
```bash
cd config-server
mvn spring-boot:run
```
Wait until you see: `Started ConfigServerApplication`

#### Step 2: Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```
Wait until you see: `Started EurekaServerApplication`
Access dashboard: `http://localhost:8761`

#### Step 3: Start Zipkin (Docker)
```bash
docker run -d -p 9411:9411 openzipkin/zipkin
```
Access dashboard: `http://localhost:9411`

#### Step 4: Start MySQL (Docker - Optional for Production Profile)
```bash
docker run -d \
  --name mysql-microservices \
  -p 3308:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=product_db \
  -e MYSQL_USER=product_user \
  -e MYSQL_PASSWORD=product_pass \
  mysql:8.0
```

### 3. Start Business Services

#### Start Authorization Service
```bash
cd authorization-service
mvn spring-boot:run
```

#### Start Product Service (Instance 1)
```bash
cd product-service
mvn spring-boot:run
```

#### Start Product Service (Instance 2) - Optional
```bash
cd product-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8095
```

#### Start Review Service (Instance 1)
```bash
cd review-service
mvn spring-boot:run
```

#### Start Review Service (Instance 2) - Optional
```bash
cd review-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8186
```

#### Start Recommendation Service (Instance 1)
```bash
cd recommendation-service
mvn spring-boot:run
```

#### Start Recommendation Service (Instance 2) - Optional
```bash
cd recommendation-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8187
```

#### Start Product Composite Service (Instance 1)
```bash
cd product-composite-service
mvn spring-boot:run
```

#### Start Product Composite Service (Instance 2) - Optional
```bash
cd product-composite-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8098
```

#### Start Product Composite Service (Instance 3) - Optional
```bash
cd product-composite-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8099
```

### 4. Start API Gateway
```bash
cd gateway
mvn spring-boot:run
```

### 5. Verify All Services

Check Eureka Dashboard: `http://localhost:8761`

You should see all services registered:
- AUTHORIZATION-SERVICE (1 instance)
- PRODUCT-SERVICE (1-3 instances)
- REVIEW-SERVICE (1-2 instances)
- RECOMMENDATION-SERVICE (1-2 instances)
- PRODUCT-COMPOSITE-SERVICE (1-3 instances)
- GATEWAY (1 instance)

---

## Configuration

### Application Profiles

#### Default Profile (Development)
- Uses H2 in-memory database
- Default ports
- Configuration from Config Server

#### Production Profile
- Uses MySQL database
- Different port configuration (90xx instead of 80xx)
- Production-grade settings

To start a service with production profile:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=production
```

### Configuration Files Location

All configuration files are stored in the Git repository configured in Config Server:
```
config-repo/
├── application.properties          # Common properties
├── gateway.properties              # Gateway configuration
├── product-service.properties      # Product service config
├── product-composite-service.properties
├── review-service.properties
├── recommendation-service.properties
└── authorization-service.properties
```

---

## Testing

### Health Checks

Check service health:
```bash
# Product Service
curl http://localhost:8085/actuator/health

# Gateway
curl http://localhost:8765/actuator/health

# Eureka
curl http://localhost:8761/actuator/health
```

### Authentication Tests

#### Test 1: Admin Login (Success)
```bash
curl -X POST http://localhost:8765/api/v1/auth/verify \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "role": "ADMIN"
  }'
```

#### Test 2: User Login (Success)
```bash
curl -X POST http://localhost:8765/api/v1/auth/verify \
  -H "Content-Type: application/json" \
  -d '{
    "username": "user",
    "password": "user123",
    "role": "USER"
  }'
```

#### Test 3: Wrong Password (Failure)
```bash
curl -X POST http://localhost:8765/api/v1/auth/verify \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "wrongpassword",
    "role": "ADMIN"
  }'
```

### Product Composite Tests

#### Without Authentication (Should Fail - 401)
```bash
curl http://localhost:8765/api/v1/product-composite/1
```

#### With Valid User Credentials (Should Succeed - 200)
```bash
curl http://localhost:8765/api/v1/product-composite/1 \
  -H "username: user" \
  -H "password: user123" \
  -H "role: USER"
```

#### With Valid Admin Credentials (Should Succeed - 200)
```bash
curl http://localhost:8765/api/v1/product-composite/1 \
  -H "username: admin" \
  -H "password: admin123" \
  -H "role: ADMIN"
```

### Create Product Test

```bash
curl -X POST http://localhost:8765/api/v1/product-composite \
  -H "Content-Type: application/json" \
  -H "username: admin" \
  -H "password: admin123" \
  -H "role: ADMIN" \
  -d '{
    "name": "Laptop HP Pavilion",
    "weight": 2,
    "reviews": [
      {
        "author": "John Doe",
        "subject": "Great product",
        "content": "I really enjoyed using this product."
      }
    ],
    "recommendations": [
      {
        "author": "Tech Reviewer",
        "rate": 90,
        "content": "Highly recommended for developers!"
      }
    ]
  }'
```

### Load Balancing Test

Make multiple requests to see load distribution:

**PowerShell:**
```powershell
for ($i=1; $i -le 10; $i++) {
    Write-Host "Request $i"
    curl http://localhost:8765/api/v1/product-composite/1 `
      -H "username: user" `
      -H "password: user123" `
      -H "role: USER"
}
```

**Bash:**
```bash
for i in {1..10}; do
  echo "Request $i"
  curl http://localhost:8765/api/v1/product-composite/1 \
    -H "username: user" \
    -H "password: user123" \
    -H "role: USER"
  sleep 1
done
```

Check the logs of different service instances to see request distribution.

### Circuit Breaker Test

#### Step 1: Stop Review Service
Stop one or all instances of review-service

#### Step 2: Make Request
```bash
curl http://localhost:8765/api/v1/product-composite/1 \
  -H "username: user" \
  -H "password: user123" \
  -H "role: USER"
```

**Expected Result:**
- Product data: Normal
- Reviews: Fallback data (author: "Fallback", subject: "Review Service Unavailable")
- Recommendations: Normal

#### Step 3: Check Circuit Breaker Status
```bash
curl http://localhost:8088/actuator/health
```

Look for circuit breaker status (OPEN/CLOSED)

---

## API Documentation

### Product Composite API

#### Get Product Composite
```http
GET /api/v1/product-composite/{productId}
Headers:
  username: user
  password: user123
  role: USER
```

**Response:**
```json
{
  "product": {
    "productId": 1,
    "name": "Laptop HP Pavilion",
    "weight": 2
  },
  "reviews": [
    {
      "reviewId": 1,
      "productId": 1,
      "author": "John Doe",
      "subject": "Great product",
      "content": "I really enjoyed using this product."
    }
  ],
  "recommendations": [
    {
      "recommendationId": 1,
      "productId": 1,
      "author": "Tech Reviewer",
      "rate": 90,
      "content": "Highly recommended!"
    }
  ]
}
```

#### Create Product Composite
```http
POST /api/v1/product-composite
Headers:
  Content-Type: application/json
  username: admin
  password: admin123
  role: ADMIN
```

**Request Body:**
```json
{
  "name": "Product Name",
  "weight": 2,
  "reviews": [
    {
      "author": "Author Name",
      "subject": "Subject",
      "content": "Review content"
    }
  ],
  "recommendations": [
    {
      "author": "Recommender",
      "rate": 85,
      "content": "Recommendation content"
    }
  ]
}
```

#### Delete Product Composite
```http
DELETE /api/v1/product-composite/{productId}
Headers:
  username: admin
  password: admin123
  role: ADMIN
```

### Product Service API

#### Get Product
```http
GET /api/v1/products/{id}
```

#### Create Product
```http
POST /api/v1/products
Content-Type: application/json

{
  "name": "Product Name",
  "weight": 2
}
```

### Review Service API

#### Get Reviews by Product
```http
GET /api/v1/reviews/product/{productId}
```

#### Create Review
```http
POST /api/v1/reviews
Content-Type: application/json

{
  "productId": 1,
  "author": "John Doe",
  "subject": "Great!",
  "content": "Review content"
}
```

### Recommendation Service API

#### Get Recommendations by Product
```http
GET /api/v1/recommendations/product/{productId}
```

#### Create Recommendation
```http
POST /api/v1/recommendations
Content-Type: application/json

{
  "productId": 1,
  "author": "Tech Expert",
  "rate": 90,
  "content": "Highly recommended"
}
```

### Authorization Service API

#### Verify Credentials (JSON Body)
```http
POST /api/v1/auth/verify
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123",
  "role": "ADMIN"
}
```

#### Verify Credentials (Headers)
```http
POST /api/v1/auth/verify-headers
username: admin
password: admin123
role: ADMIN
```

---

## Features Demonstrated

### 1. Service Discovery
- Eureka Server for service registration
- Automatic service discovery
- Health monitoring

### 2. API Gateway
- Single entry point
- Request routing based on path
- Load balancing
- Authentication filter

### 3. Load Balancing
- Multiple instances of each service
- Round-robin distribution
- Client-side load balancing with Spring Cloud LoadBalancer

### 4. Circuit Breaker
- Resilience4j implementation
- Fallback methods
- Graceful degradation
- Circuit state monitoring

### 5. Centralized Configuration
- Config Server with Git backend
- Profile-specific configurations
- Dynamic configuration refresh

### 6. Distributed Tracing
- Zipkin integration
- Request flow visualization
- Performance analysis
- Cross-service tracing

### 7. Security
- Custom authentication service
- Role-based access control
- Gateway-level authentication filter

### 8. Monitoring and Health Checks
- Spring Boot Actuator
- Health endpoints
- Metrics exposure
- Circuit breaker status

### 9. Data Validation
- Jakarta Bean Validation
- Custom validators
- Request/response validation

### 10. Error Handling
- Global exception handlers
- Consistent error responses
- Fallback mechanisms

---

## Project Structure

```
product-tp-note/
├── config-server/                    # Configuration server
│   ├── src/main/java/
│   └── src/main/resources/
├── eureka-server/                    # Service discovery
│   ├── src/main/java/
│   └── src/main/resources/
├── gateway/                          # API Gateway
│   ├── src/main/java/
│   │   ├── client/                   # Feign clients
│   │   ├── config/                   # Configuration classes
│   │   ├── dto/                      # DTOs
│   │   └── filter/                   # Gateway filters
│   └── src/main/resources/
├── authorization-service/            # Authentication service
│   ├── src/main/java/
│   │   ├── config/                   # Configuration
│   │   ├── controller/               # REST controllers
│   │   ├── domain/                   # Entity classes
│   │   ├── repository/               # JPA repositories
│   │   └── service/                  # Business logic
│   └── src/main/resources/
├── product-composite-service/        # Aggregation service
│   ├── src/main/java/
│   │   ├── client/                   # Feign clients
│   │   ├── controller/
│   │   └── service/
│   └── src/main/resources/
├── product-service/                  # Product management
│   ├── src/main/java/
│   │   ├── controller/
│   │   ├── domain/
│   │   ├── repository/
│   │   └── service/
│   └── src/main/resources/
├── review-service/                   # Review management
│   ├── src/main/java/
│   └── src/main/resources/
├── recommendation-service/           # Recommendation management
│   ├── src/main/java/
│   └── src/main/resources/
├── config-repo/                      # Configuration repository
│   ├── application.properties
│   ├── gateway.properties
│   ├── product-service.properties
│   └── ...
└── README.md
```

---

## Troubleshooting

### Service Not Registering with Eureka

**Problem:** Service doesn't appear in Eureka dashboard

**Solutions:**
1. Check if Eureka Server is running
2. Verify `eureka.client.service-url.defaultZone` in configuration
3. Check network connectivity
4. Wait 30-60 seconds for registration to complete

### Gateway 500 Error

**Problem:** Getting 500 Internal Server Error from Gateway

**Solutions:**
1. Check if all required services are running
2. Verify service registration in Eureka
3. Check Gateway logs for detailed error
4. Ensure `HttpMessageConverters` bean is configured

### Circuit Breaker Not Working

**Problem:** No fallback data when service is down

**Solutions:**
1. Verify Resilience4j configuration
2. Check fallback method signature matches
3. Use `.subscribeOn(Schedulers.boundedElastic())` for blocking calls
4. Check circuit breaker status via actuator endpoint

### Load Balancer Not Distributing Requests

**Problem:** All requests go to same instance

**Solutions:**
1. Verify multiple instances are registered in Eureka
2. Check load balancer configuration
3. Ensure service names match in Eureka and Feign clients

### H2 Console Not Accessible

**Problem:** Cannot access H2 console

**Solutions:**
1. Check if `spring.h2.console.enabled=true`
2. Verify path: `/h2-console`
3. Use correct JDBC URL from logs

### MySQL Connection Issues

**Problem:** Cannot connect to MySQL in production profile

**Solutions:**
1. Verify MySQL container is running: `docker ps`
2. Check connection properties
3. Ensure database and user exist
4. Verify port mapping (3308:3306)

### Zipkin Not Showing Traces

**Problem:** No traces visible in Zipkin

**Solutions:**
1. Verify Zipkin is running: `http://localhost:9411`
2. Check if services have tracing dependencies
3. Make some requests to generate traces
4. Check Zipkin connection in logs

---

## Port Configuration

| Service | Default Port | Production Port | Additional Instances |
|---------|-------------|-----------------|---------------------|
| Config Server | 8888 | 8888 | - |
| Eureka Server | 8761 | 8761 | - |
| Gateway | 8765 | 8765 | - |
| Authorization | 8089 | 9089 | - |
| Product Composite | 8088 | 9088 | 8098, 8099 |
| Product Service | 8085 | 9085 | 8095, 8096 |
| Review Service | 8086 | 9086 | 8186 |
| Recommendation | 8087 | 9087 | 8187 |
| Zipkin | 9411 | 9411 | - |
| MySQL | 3308 | 3308 | - |

---

## Learning Objectives

This project demonstrates:

1. **Microservices Architecture** - Decomposing application into small, independent services
2. **Service Discovery** - Dynamic service registration and discovery
3. **API Gateway Pattern** - Single entry point for clients
4. **Load Balancing** - Distributing requests across multiple instances
5. **Circuit Breaker Pattern** - Handling failures gracefully
6. **Distributed Tracing** - Tracking requests across services
7. **Centralized Configuration** - Managing configuration externally
8. **Security** - Authentication and authorization
9. **Monitoring** - Health checks and metrics
10. **Resilience** - Building fault-tolerant systems

---

## Additional Resources

- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Resilience4j Documentation](https://resilience4j.readme.io/)
- [Netflix Eureka](https://github.com/Netflix/eureka)
- [Zipkin Documentation](https://zipkin.io/)

---

## Authors

- Youssef - Initial work and development

---

## License

This project is for educational purposes.

---

## Acknowledgments

- Spring Cloud team for excellent microservices tools
- Netflix OSS for Eureka
- Resilience4j team for circuit breaker implementation
- OpenZipkin for distributed tracing

---

## Contact

For questions or issues, please open an issue in the repository.

---

**Happy Coding!**
