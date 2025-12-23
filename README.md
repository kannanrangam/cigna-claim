# cigna-claim-service (multi-module)

Modules:
- eureka-server (8761)
- api-gateway (8080)
- user-service (8081)
- claim-service (8082)

Build & run locally (from project root):
1. mvn clean package -DskipTests
2. Run modules from IDE or use docker-compose

Run with Docker Compose:
1. docker compose up --build

Test:
- Eureka: http://localhost:8761
- Claim via gateway: http://localhost:8080/claims/user/1001
- Direct: http://localhost:8082/claims/user/1001
