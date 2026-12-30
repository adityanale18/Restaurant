# Restaurant services

This repository contains nine independently buildable Spring Boot services. The root
Maven project aggregates them for convenience; each service has its own `pom.xml`,
application entry point, configuration, and container image.

## Services

| Service | Local port | Responsibility |
| --- | ---: | --- |
| Auth | 8081 | Authentication and identity |
| Menu | 8082 | Menu items and availability |
| Orders | 8083 | Order lifecycle |
| Tables | 8084 | Table inventory and seating |
| Payments | 8085 | Payment operations |
| Billing | 8086 | Bills and charges |
| Kitchen | 8087 | Kitchen order preparation and status |
| Admin | 8088 | Restaurant administration |
| Cashier | 8089 | Checkout and cashier operations |

Services are intended to expose REST APIs and own their data. This starter does not
include domain endpoints, persistence, or service-to-service calls because the
original project contained no business logic to migrate. Add those with the relevant
service's use cases rather than introducing a shared database or shared domain model.

Each service exposes Spring Boot Actuator health at `/actuator/health`.

## Build and run

Build and test all services from the repository root:

```powershell
.\mvnw.cmd test
```

Build or run one service independently:

```powershell
.\mvnw.cmd -f services\menu-service\pom.xml package
.\mvnw.cmd -f services\menu-service\pom.xml spring-boot:run
```

Run all services in containers:

```powershell
docker compose up --build
```

Health URLs are available on ports 8081 through 8089 in the order listed above.
