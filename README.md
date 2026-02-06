# Microservices Assessment (Java 8) – Student Management & Fee Collection

This repo contains **two Spring Boot microservices** implemented in **Java 8** (Spring Boot **2.7.18**).

- **student-service** (port **8081**): Add / Get Student
- **fee-service** (port **8082**): Collect Fee, Generate Receipt, View Receipts

Tech:
- Java 8
- Spring Boot 2.7.18
- Spring Web, Spring Data JPA, Bean Validation
- H2 in-memory database
- Swagger/OpenAPI (springdoc 1.7.0)
- Resilience4j (retry + circuit breaker) for inter-service call
- Clean error handling

## Run

### 1) Start student-service
```bash
cd student-service
mvn clean spring-boot:run
```
Swagger: http://localhost:8081/swagger-ui.html  
H2 console: http://localhost:8081/h2-console

### 2) Start fee-service
```bash
cd fee-service
mvn clean spring-boot:run
```
Swagger: http://localhost:8082/swagger-ui.html  
H2 console: http://localhost:8082/h2-console

## API Quick Test

### Create Student (student-service)
POST http://localhost:8081/api/v1/students
```json
{
  "studentId": "S9001",
  "studentName": "Fatima Ali",
  "grade": "4",
  "mobileNumber": "+971501112223",
  "schoolName": "Skiply School of Excellence"
}
```

### Collect Fee (fee-service)
POST http://localhost:8082/api/v1/fees/collect
```json
{
  "studentId": "S9001",
  "amount": 100.00,
  "paymentMethod": "CARD",
  "currency": "AED"
}
```

### View Receipt by Reference
GET http://localhost:8082/api/v1/receipts/{referenceNumber}

### View Receipts for Student
GET http://localhost:8082/api/v1/receipts?studentId=S9001
