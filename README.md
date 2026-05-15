# PCIFMS — Police Crime Intelligence & FIR Management System
## Java 17 + Spring Boot 3 + MongoDB

## Quick Start

### Prerequisites
- Java 17+  |  Maven 3.8+  |  MongoDB 6+ on localhost:27017

### Run Each Service (separate terminals)
```
cd auth-service       && mvn spring-boot:run   # Port 8081
cd citizen-service    && mvn spring-boot:run   # Port 8082
cd station-service    && mvn spring-boot:run   # Port 8083
cd criminal-service   && mvn spring-boot:run   # Port 8084
cd analytics-service  && mvn spring-boot:run   # Port 8085
cd court-service      && mvn spring-boot:run   # Port 8086
cd jail-service       && mvn spring-boot:run   # Port 8087
cd cyber-service      && mvn spring-boot:run   # Port 8088
cd sos-service        && mvn spring-boot:run   # Port 8089
cd api-gateway        && mvn spring-boot:run   # Port 8080
```

## Default Users (auto-seeded)
| Role     | Email                    | Password    |
|----------|--------------------------|-------------|
| Admin    | admin@pcifms.gov.in      | Admin@123   |
| Citizen  | citizen@test.com         | Test@123    |
| Officer  | officer@pcifms.gov.in    | Officer@123 |
| SI       | si@pcifms.gov.in         | SI@123456   |
| SP       | sp@pcifms.gov.in         | SP@123456   |
| Court    | court@pcifms.gov.in      | Court@123   |
| Jail     | jail@pcifms.gov.in       | Jail@1234   |
| Cyber    | cyber@pcifms.gov.in      | Cyber@123   |

## Swagger UI
http://localhost:{port}/swagger-ui.html  (each service)
