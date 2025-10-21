# Highload Architecture Mini (RabbitMQ + Postgres + OpenTelemetry)

## What’s included
- `order-api` — REST API with Idempotency + Outbox → Rabbit
- `orchestrator-service` — Consumes `ORDER_CREATED`, calls Inventory + Payment
- `payment-sim` — Simulated PSP
- `inventory-sim` — Simulated inventory
- `docker-compose.yml` — Postgres, RabbitMQ, Jaeger (OTLP)

## Run locally
1. Start infra
   ```bash
   docker compose up -d
   # Rabbit UI: http://localhost:15672 (guest/guest)
   # Jaeger UI: http://localhost:16686
   ```
2. Build all
   ```bash
   mvn -q -DskipTests clean install
   ```
3. Run services (separate terminals)
   ```bash
   mvn -q spring-boot:run -pl order-api
   mvn -q spring-boot:run -pl orchestrator-service
   mvn -q spring-boot:run -pl payment-sim
   mvn -q spring-boot:run -pl inventory-sim
   ```
4. Create an order (idempotent)
   ```bash
   curl -X POST http://localhost:8081/orders      -H "Content-Type: application/json"      -H "Idempotency-Key: abc-123"      -d '{"customerId":"c1","amount":100.50}'
   ```

   Run the same command again — you should see `Idempotency-Replayed: true` and same response.

5. Observe
   - Rabbit queues: `orders.exchange`, `orders.created.q`
   - Traces: open Jaeger UI → Search Service: `order-api` / `orchestrator-service` / `payment-sim` / `inventory-sim`

## Notes
- DB schema is auto-created (JPA `ddl-auto=update`).
- Outbox publisher flushes every 300 ms.
- Tracing uses Micrometer Tracing + OTLP to Jaeger.
