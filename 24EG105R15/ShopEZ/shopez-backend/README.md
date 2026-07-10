# ShopEZ Backend - Spring Boot Application

RESTful API backend for ShopEZ e-commerce platform built with Spring Boot, Spring Security, and MySQL.

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shopez
spring.datasource.username=root
spring.datasource.password=your_password
```

### Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

Server runs on: `http://localhost:8080/api`

### Database

Run SQL schema to create tables:

```bash
mysql -u root -p shopez < database_schema.sql
```

## API Documentation

All endpoints are prefixed with `/api`

### Authentication
- Register: `POST /auth/register`
- Login: `POST /auth/login`
- Current User: `GET /auth/me`

Use JWT token in Authorization header:
```
Authorization: Bearer <token>
```

## Project Structure

```
src/main/java/com/shopez/
├── controller/          # REST endpoints
├── service/            # Business logic
├── model/              # JPA entities
├── repository/         # Data access
├── dto/                # Transfer objects
├── security/           # JWT & security
└── config/             # Spring config
```

## Testing

```bash
mvn test
```

## Deployment

```bash
mvn clean package
java -jar target/shopez-backend-1.0.0.jar
```
