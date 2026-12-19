# PMS Tutorial Plan

Roadmap for the rest of Chris Blakely's *Java Spring Boot Microservices* course
(repo: https://github.com/chrisblakely01/java-spring-microservices).

## Done so far
- [x] patient-service with H2 + seed data (`data.sql`)
- [x] Layers: controller → service → repository → model, with DTOs + mapper
- [x] `GET /patients`, `POST /patients`
- [x] Request validation (`@Valid`) and `GlobalExceptionHandler`
- [x] Duplicate email check (`EmailAlreadyExistsException`) + logging

## 1. Finish patient-service CRUD
- [ ] `PUT /patients/{id}` — update a patient
- [ ] `PatientNotFoundException` → 404
- [ ] `DELETE /patients/{id}`
- [ ] Validation groups (e.g. `registeredDate` required on create only)
- [ ] `existsByEmailAndIdNot` so an update can keep its own email

## 2. API documentation
- [ ] springdoc-openapi → Swagger UI at `/swagger-ui.html`
- [ ] `@Tag` / `@Operation` on endpoints

## 3. Docker + PostgreSQL
- [ ] Dockerfile for patient-service
- [ ] PostgreSQL in Docker; switch from H2 via environment variables
- [ ] Run services on a Docker network

## 4. Billing service (gRPC)
- [ ] New `billing-service`
- [ ] `.proto` file + generated Java classes
- [ ] patient-service calls billing-service over gRPC when a patient is created

## 5. Kafka + analytics service
- [ ] Kafka in Docker
- [ ] patient-service publishes a "patient created" event (Protobuf)
- [ ] New `analytics-service` consumes the events

## 6. API gateway
- [ ] `api-gateway` with Spring Cloud Gateway
- [ ] Single entry point (port 4004) routing to each service

## 7. Auth service (JWT)
- [ ] `auth-service`: users table, BCrypt, `POST /login` returns a JWT
- [ ] `/validate` endpoint
- [ ] Gateway filter checks the JWT before forwarding to patient-service

## 8. Integration tests
- [ ] `integration-tests` module with RestAssured
- [ ] Log in → call `/patients` through the gateway

## 9. AWS deployment (LocalStack)
- [ ] AWS CDK (Java) infrastructure as code
- [ ] VPC, ECS Fargate, RDS PostgreSQL, MSK (Kafka), load balancer
- [ ] Deploy to LocalStack (runs locally, free)

## Final architecture
```
Client ──► API Gateway ──(JWT check via auth-service)──► patient-service ──gRPC──► billing-service
                                                              │
                                                              └──Kafka event──► analytics-service
```

> Sections 3–9 need Docker Desktop installed.
