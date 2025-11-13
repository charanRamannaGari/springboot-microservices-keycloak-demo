# Spring Boot Microservices (IntelliJ) - Keycloak Demo (Final)

This project runs locally in IntelliJ and uses Keycloak (local) for authentication.

Modules:
- api-gateway (port 8081)
- user-service (port 8082) — package com.java.example.service
- order-service (port 8083)
- keycloak/realm-export.json (import into Keycloak admin)
- postman_collection.json for testing

Prereqs:
- JDK 11
- Maven
- IntelliJ
- Keycloak 17.x (JDK 11 compatible)
- MySQL (running locally)

Quick start:
1. Start Keycloak 17.x: unzip distribution and run `bin/kc.bat start-dev` (Windows) or `./kc.sh start-dev` (Linux/Mac).
2. In Keycloak admin import `keycloak/realm-export.json`.
3. Create local MySQL DB `demo_db` with root/rootpass:
   - mysql -u root -p
   - CREATE DATABASE demo_db;
4. In IntelliJ import project as Maven project (open the root folder).
5. Run (any order):
   - UserServiceApplication (port 8082) — main class in package com.java.example.service
   - OrderServiceApplication (port 8083)
   - GatewayApplication (port 8081)
6. Obtain token (example curl):
   curl -X POST "http://localhost:8080/realms/demo/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "username=alice&password=alice&grant_type=password&client_id=springboot-gateway&client_secret=gateway-secret"
7. Test endpoints with Authorization header `Bearer <access_token>`:
   - GET http://localhost:8081/users/me
   - GET http://localhost:8081/orders

Notes:
- If IntelliJ shows "file located outside source root" mark `user-service/src/main/java` as Sources Root.
