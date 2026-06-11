# TradeFlow CRM V1

TradeFlow is a desktop-first foreign trade CRM concept backed by a Spring Boot API. This repository currently contains the first runnable backend slice for the V1 closed loop: login, customers, tasks, orders, files, income/cost records, status timeline, and profit calculation.

## Technology baseline

- Java 21
- Spring Boot 4
- PostgreSQL
- Flyway
- Spring Security with BCrypt password hashing
- JWT token issuance
- MinIO-compatible file metadata flow
- OpenAPI / Swagger UI
- Docker Compose for PostgreSQL and MinIO

## Implemented backend scope

- `POST /api/v1/auth/login`
- `GET|POST|GET by id|PUT|DELETE /api/v1/customers`
- `GET|POST|GET by id|PUT|DELETE /api/v1/tasks`
- `POST /api/v1/tasks/{id}/complete`
- `GET /api/v1/tasks/quadrants`
- `PUT /api/v1/tasks/{id}/quadrant`
- `GET|POST|GET by id|PUT|DELETE /api/v1/orders`
- `PUT /api/v1/orders/{id}/status`
- `GET /api/v1/orders/{id}/timeline`
- `GET /api/v1/orders/{id}/profit`
- `GET|POST /api/v1/orders/{orderId}/payments`
- `PUT|DELETE /api/v1/payments/{id}`
- `GET|POST /api/v1/orders/{orderId}/costs`
- `PUT|DELETE /api/v1/costs/{id}`
- `POST /api/v1/files/upload`
- `GET /api/v1/files/{id}`
- `GET /api/v1/files/{id}/download`
- `DELETE /api/v1/files/{id}`
- `GET /api/v1/system/configs`
- `GET|PUT|POST test /api/v1/system/configs/minio`

All JSON endpoints return the common envelope:

```json
{
  "success": true,
  "message": "OK",
  "data": {}
}
```

## Quick start

### 1. Start infrastructure

```bash
docker compose up -d postgres minio
```

PostgreSQL listens on `localhost:5432` and MinIO listens on `localhost:9000` with console on `localhost:9001`.

### 2. Run the backend

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

### 3. Open Swagger

```text
http://localhost:8080/swagger-ui.html
```

### 4. Login

Default seeded user:

```json
{
  "username": "max",
  "password": "123456"
}
```

## Minimum closed-loop smoke flow

1. Login with `max / 123456`.
2. Create a customer using `POST /api/v1/customers`.
3. Create a task using `POST /api/v1/tasks`.
4. Upload a PI file using `POST /api/v1/files/upload` with `businessType=ORDER_PI`.
5. Create an order using `POST /api/v1/orders` and set `piFileId` to the uploaded file id.
6. Add a deposit using `POST /api/v1/orders/{orderId}/payments` with `paymentType=DEPOSIT`.
7. Add a factory cost using `POST /api/v1/orders/{orderId}/costs` with `costType=FACTORY_COST`.
8. Change the order status to `PRODUCTION` using `PUT /api/v1/orders/{id}/status`.
9. Upload a production image using `POST /api/v1/files/upload` with `businessType=PRODUCTION`.
10. Add a balance payment using `paymentType=BALANCE`.
11. Add a shipping cost using `costType=TRUCKING` or `LOCAL_CHARGE`.
12. Query `GET /api/v1/orders/{id}/profit`.
13. Change the order status to `COMPLETED`.

## Database

Flyway creates the V1 table set, including users/roles/permissions, customers, contacts, follow records, tasks, calendar events, products, quotations, samples, orders, order timelines, payments, order costs, file resources, system configs, and operation logs.

All implemented business deletes are soft deletes by setting `deleted = true`.

## Desktop client status

The WPF/.NET desktop client is intentionally not scaffolded in this first backend slice. The next phase should add `TradeFlow.Desktop` with MVVM, shared theme resources, API client services, SQLite cache, and sync queue as specified in the product plan.
