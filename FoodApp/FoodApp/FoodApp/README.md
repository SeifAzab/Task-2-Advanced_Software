# FoodApp - Microservices

Pattern: **Microservices**. The monolith was split into two separate apps:

| Service | Team | Owns | Port |
|---|---|---|---|
| menu-service | Restaurant | menu prices | 8081 |
| order-service | Orders | orders | 8082 |

order-service calls `GET menu-service/menu/price?item=...` to get the price.

## Why (team notes)
- Two teams, separate releases: each service has its own pom and jar, built and deployed alone.
- 30x load on Friday: only order-service is scaled (more instances). menu-service stays small.
- Own data: `menuPrices` only exists in menu-service, `orders` only in order-service.

## SOLID
- **S** Each class has one job: Controller (HTTP), OrderService (business rules), Repository (storage), RestMenuClient (HTTP call to menu).
- **O** New storage or a new way to get prices = new class implementing the interface; no change to existing classes.
- **L** Any `MenuClient` / `OrderRepository` / `MenuRepository` implementation can replace another (tests use fakes).
- **I** Small interfaces: `MenuClient` has 1 method, `OrderRepository` has 2, `MenuRepository` has 1.
- **D** Controllers depend on `OrderService` / `MenuRepository`, and `OrderService` depends on the `MenuClient` and `OrderRepository` interfaces, never on concrete classes.

## Run
```
cd menu-service  && mvn spring-boot:run     (terminal 1)
cd order-service && mvn spring-boot:run     (terminal 2)

curl -X POST "localhost:8082/orders?customer=ali&item=pizza"   -> Order for pizza costs 120.0 EGP
curl -X POST "localhost:8082/orders?customer=ali&item=sushi"   -> Error: not on the menu
```

## Prove it
- Behaviour unchanged: `mvn test` in each folder. OrderServiceTest checks the exact same responses as the old FoodApp.
- Problem solved: each service builds alone (`mvn package` in its own folder); to scale ordering, run extra order-service
  instances on other ports (`--server.port=8083`) while menu-service stays at one instance.
