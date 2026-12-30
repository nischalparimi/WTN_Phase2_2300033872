# Agriculture Marketplace Backend

The Maven reactor contains Eureka Discovery Server, API Gateway, a foundation sample service, AuthService, FarmerService, ProductService, shared Kafka event contracts, InventoryService, OrderService, PaymentService, and NotificationService. Every business service uses its own Capstone MySQL schema. Product images are validated and stored in ProductService; no local upload files are created.

## Requirements and isolated infrastructure

- JDK 21
- Maven 3.9.9
- Docker Desktop with the Docker engine running
- Windows PowerShell

The WTN lab MySQL and Kafka services are not used. This Compose project uses its own MySQL 8.4 container on `127.0.0.1:3310` and Kafka 4.1.2 broker on `127.0.0.1:9093`, with separate named volumes. Schemas are `agri_auth`, `agri_farmer`, `agri_product`, `agri_inventory`, `agri_order`, `agri_payment`, and `agri_notification`. InventoryService owns stock quantities; ProductService has no inventory or stock field.

From PowerShell:

```powershell
Set-Location (Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Backend')
if (-not (Test-Path .env)) { Copy-Item .env.example .env }
notepad .env
```

For first setup, replace every `replace-with-...` placeholder with a unique local secret. Set `AUTH_JWT_SECRET` to at least 32 random bytes, set a unique `AUTH_ADMIN_PASSWORD` of at least 12 characters, and set `AUTH_ADMIN_BOOTSTRAP_ENABLED=true` only when creating the first local Admin. `.env` is ignored by Git. If it already contains local values, preserve them and add only missing settings. AuthService creates the bootstrap Admin only when the configured email does not already exist; an existing account is not promoted or reset.

Start the existing isolated infrastructure without recreating its containers:

```powershell
docker compose start
docker compose ps
```

`docker compose up -d --wait` is only for a first local setup where these Capstone containers have not yet been created.

MySQL initializes the seven Capstone service databases in its own volume. Kafka uses a separate broker and volume. Neither mounts or alters lab database or Kafka data.

## Build and test

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$mvnCmd = Get-ChildItem -Path "$env:USERPROFILE\.m2\wrapper\dists\apache-maven-3.9.9\*\bin\mvn.cmd" -File | Select-Object -First 1
& $mvnCmd.FullName -B verify
```

Tests use H2 and do not modify the Capstone MySQL database. The full reactor verifies Discovery Server, Gateway routes, the sample service, AuthService, FarmerService, ProductService, the shared event contracts, InventoryService, OrderService, PaymentService, and NotificationService.

## Run services

Run `mvn -B verify` from this directory first. It builds executable service jars and runs tests; each jar contains its shared event-contract dependency. Open one PowerShell terminal per service, set JDK 21 as in the build section, and use the Backend directory as the working directory so Spring loads `Backend\.env`:

```powershell
$backend = Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Backend'
Set-Location $backend
```

Start Eureka first, then the business services, and Gateway last:

```powershell
java -jar .\discovery-server\target\discovery-server-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\auth-service\target\auth-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\farmer-service\target\farmer-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\product-service\target\product-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\inventory-service\target\inventory-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\order-service\target\order-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\payment-service\target\payment-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\notification-service\target\notification-service-0.1.0-SNAPSHOT.jar
```

```powershell
java -jar .\api-gateway\target\api-gateway-0.1.0-SNAPSHOT.jar
```

The foundation sample service can also be run with `java -jar .\sample-service\target\sample-service-0.1.0-SNAPSHOT.jar`; it is not required by the marketplace workflows.

Default ports: Eureka `8761`, Gateway `8088`, optional foundation SampleService `8095`, AuthService `8096`, FarmerService `8097`, ProductService `8098`, InventoryService `8099`, OrderService `8100`, PaymentService `8101`, and NotificationService `8102`. The Gateway may take one Eureka registry refresh interval to discover a newly started service. Stop application processes with Ctrl+C. To stop only the isolated containers while retaining their data, run `docker compose stop` from `Backend`.

## API and OpenAPI

All service APIs are routed through `http://localhost:8088`. Gateway Swagger UI is `http://localhost:8088/swagger-ui.html`; service documents are `/api/auth/v3/api-docs`, `/api/farmers/v3/api-docs`, `/api/products/v3/api-docs`, `/api/inventory/v3/api-docs`, `/api/orders/v3/api-docs`, `/api/payments/v3/api-docs`, and `/api/notifications/v3/api-docs`.

Auth responses contain an access JWT but never a refresh token. Registration, login, and refresh set the `Secure`, `HttpOnly`, `SameSite=Strict`, `/api/auth`-scoped refresh cookie. Refresh rotates it; logout revokes it and the presented access token, then clears the cookie. The `AUTH_REFRESH_COOKIE_SECURE` setting defaults to true. Public registration only permits FARMER and CUSTOMER; Admin accounts require the protected bootstrap or Admin-only creation flow.
## API and authorization reference

All paths use `http://localhost:8088` as their base. Unless a row says Public, send `Authorization: Bearer <accessToken>`. OpenAPI documents served by the Gateway are the request/response contract and include parameter and DTO validation details.

| Area | Methods and paths | Permission |
| --- | --- | --- |
| Authentication | `POST /api/auth/register`, `/login`, `/refresh`, `/logout`; `GET /api/auth/me`, `/farmers/protected`, `/customers/protected`, `/admin/protected`; `POST /api/auth/admin/users` | Register/login/refresh public; registration FARMER/CUSTOMER only. `/me` authenticated. Protected role routes match their role. Admin creation ADMIN. Refresh/logout use the HttpOnly cookie; logout also sends the current bearer token to revoke it. |
| Farmer profiles | `GET/POST /api/farmers`; `GET /api/farmers/me`; `GET/PUT/DELETE /api/farmers/{id}` | Farmer creates/reads/updates/deletes own profile; Admin can list and manage profiles. |
| Categories | `GET /api/categories`, `GET /api/categories/{id}`, `POST /api/categories`, `PUT /api/categories/{id}`, `DELETE /api/categories/{id}` | Reads public; writes ADMIN. Category deletion can be rejected while referenced by products. |
| Products | `GET /api/products` with `q`, `categoryId`, `farmerId`, `minPrice`, `maxPrice`, `page`, `size`, `sortBy`, `direction`; `GET /api/products/{id}`; `POST /api/products`; `PUT/DELETE /api/products/{id}`; `POST /api/products/{id}/image`; `GET /api/products/{id}/image` | Reads public. FARMER manages owned products; ADMIN can manage all. Image upload accepts validated JPEG/PNG/WebP within configured byte limit. |
| Inventory | `POST /api/inventory/stocks`; `GET /api/inventory/products/{productId}`; `PUT /api/inventory/products/{productId}/stock` | Owning FARMER or ADMIN. InventoryService is authoritative for stock; reservations are internal Kafka workflow operations. |
| Cart and orders | `GET /api/cart`; `POST /api/cart/items`; `PUT /api/cart/items/{productId}?quantity=...`; `DELETE /api/cart/items/{productId}`; `POST /api/orders/checkout`; `GET /api/orders`; `GET /api/orders/{id}` | CUSTOMER owns their cart and orders; ADMIN can list/view all orders. Checkout is asynchronous and returns HTTP 202. |
| Sandbox payments | `GET /api/payments/orders/{orderId}` | Owning CUSTOMER or ADMIN; read-only result. No card data is accepted or stored. |
| Notifications | `GET /api/notifications`; `PATCH /api/notifications/{id}/read`; `POST /api/notifications/read-all` | Authenticated user can read and update only their notifications. |

There is no user search/list API, Customer profile update API, Farmer received-order/sales-report API, or Admin order cancellation/state override API. The corresponding frontend views or controls are informational where documented; they do not fabricate data or claim those operations exist.

## Kafka topics and event flow

| Topic | Producer | Consumer / effect |
| --- | --- | --- |
| `orders.placed` | OrderService outbox | InventoryService attempts an atomic all-lines stock reservation; result is `inventory.reserved` or `inventory.rejected`. |
| `inventory.reserved` | InventoryService outbox | OrderService records reservation success and emits `payments.requested`. |
| `inventory.rejected` | InventoryService outbox | OrderService records rejection; NotificationService can persist a status update. |
| `payments.requested` | OrderService outbox | PaymentService records the selected sandbox result once per event/order. |
| `payments.succeeded` / `payments.failed` | PaymentService outbox | OrderService records `PAID` or `PAYMENT_FAILED`; on success it triggers reservation fulfillment, while on failure it emits `inventory.release`. |
| `inventory.release` | OrderService outbox | InventoryService releases reservations for failed/cancelled payment paths. |
| `inventory.low-stock` | InventoryService outbox | NotificationService persists stock alerts. |
| `orders.status` | OrderService outbox | NotificationService persists order status notifications. |

Each producer transaction saves business state and an `event_outbox` row in its own schema. A scheduled publisher sends pending rows, persists retry count and capped exponential backoff on send failure, and marks successful broker acknowledgements published. Consumers record event IDs in their own `processed_events` table in the processing transaction. Consumer retries and `.DLT` routing are configured. Kafka and SQL cannot share a single atomic commit here; the design is deliberately at-least-once with idempotent consumers.

## Database ownership

| Schema | Owning service | Main persisted records |
| --- | --- | --- |
| `agri_auth` | AuthService | Accounts, roles, refresh-token hashes, revoked access-token IDs |
| `agri_farmer` | FarmerService | Farmer profiles |
| `agri_product` | ProductService | Categories, products, validated image bytes |
| `agri_inventory` | InventoryService | Stock/version, reservations, reservation lines, outbox |
| `agri_order` | OrderService | Cart items, orders, lines, status history, processed events, outbox |
| `agri_payment` | PaymentService | Sandbox payments, processed events, outbox |
| `agri_notification` | NotificationService | Notifications, processed events |

Only in-service foreign keys are used. Product, user, and order references crossing services are IDs in DTOs/events; a service never reads or writes another service's schema directly.

## Verification record — 2026-12-30

The full JDK 21/Maven 3.9.9 reactor passed with 12 modules and 30 tests (0 failures, 0 errors, 0 skipped). Frontend lint, 8 tests, TypeScript/Vite production build, and `npm audit --audit-level=low` passed; the audit reported 0 vulnerabilities.

Live Gateway checks confirmed Eureka/service health, OpenAPI routing, Farmer and Customer registration/login, refresh rotation and logout revocation, Farmer role access and cross-role denial, product and stock setup, Customer cart and checkout, sandbox success/failure, inventory fulfillment/release, and persisted notifications. The two new orders reached `PAID`/`SUCCEEDED` and `PAYMENT_FAILED`/`FAILED`; inventory settled at 9 on hand and 0 reserved. The three producer outboxes had no pending rows after publication. Existing verification and application data remain in isolated Capstone schemas; no lab database or Kafka was used.

Live startup initially exposed a Hibernate mismatch between the outbox entity CLOB mapping and MySQL `LONGTEXT`. All three producer entities now explicitly map `LONGVARCHAR`/`LONGTEXT`; the reactor passed again and all services started. The V2 outbox migrations were additive. Remaining operational caveats are the Flyway/MySQL 8.4 compatibility warning, at-least-once delivery with consumer idempotency, and the API gaps noted above.
## Submission guides

- [`../README.md`](../README.md) — project overview, architecture and database diagrams, ports, configuration reference, screenshots, and final status.
- [`../DEMO_GUIDE.md`](../DEMO_GUIDE.md) — Farmer, Customer, checkout, and Admin walkthrough.
