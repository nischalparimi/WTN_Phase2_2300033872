# Project 17: GoodHarvest Agriculture Marketplace

**Student:** Parimi Nischal

**Repository:** WTN-FullStack-Lab-Exercises
**Scope:** Individual Capstone in `Capstone_Project/`; the Wipro labs remain separate.

**Project guides:** [Backend setup and API guide](Backend/README.md) · [Frontend guide](Frontend/README.md) · [Demonstration guide](DEMO_GUIDE.md)

## Project overview

GoodHarvest is an agriculture marketplace that connects local farmers with customers. Farmers publish farm profiles and products, maintain stock, and receive order-related updates. Customers search the catalogue, manage a cart, place orders, select a clearly labelled sandbox payment outcome, and follow order status. Admins manage marketplace categories and have wider oversight of farmer profiles, products, orders, and sandbox payments.

### Main features

- Public marketplace, product search and details, Farmer and Customer registration, and sign-in.
- Farmer profile, product and image management, and stock quantities with reservations.
- Customer cart, checkout, order history and tracking, sandbox payment status, and notifications.
- Admin category and catalogue management, all-order viewing, Farmer profile oversight, and read-only sandbox payment monitoring.
- JWT role and ownership checks, BCrypt password hashes, rotating refresh cookies, and asynchronous Kafka workflows.

### Technology stack

| Area | Technology |
| --- | --- |
| Frontend | React 18, TypeScript, Vite, Tailwind CSS, React Router, Axios, Context API, Vitest |
| Backend | Java 21, Spring Boot 3, Spring Security, Spring Data JPA, Bean Validation, Springdoc OpenAPI |
| Services | Eureka Discovery, Spring Cloud Gateway, Auth, Farmer, Product, Inventory, Order, Payment, Notification |
| Data | MySQL 8.4, service-owned schemas, Flyway migrations, H2 for automated integration tests |
| Messaging | Apache Kafka, service-local transactional outboxes, event-ID consumer idempotency, retry and DLT handling |
| Build and runtime | Maven 3.9.9, npm, Docker Compose |

## Architecture

The application uses a React + TypeScript frontend and a Java 21 / Spring Boot Maven backend. Eureka provides service discovery; Spring Cloud Gateway exposes the APIs on port 8088. AuthService issues JWTs and manages Farmer, Customer, and Admin roles. FarmerService and ProductService manage farm profiles and the public catalogue. InventoryService owns stock and reservations. OrderService coordinates checkout, PaymentService provides sandbox-only outcomes, and NotificationService stores user notifications. Kafka carries asynchronous order, inventory, payment, and notification events. Each business service has its own schema in the isolated Capstone MySQL container.

```text
Browser (Vite :5173) -> API Gateway :8088 -> Eureka-discovered services
                                              | Auth :8096
                                              | Farmer :8097
                                              | Product :8098
                                              | Inventory :8099
                                              | Order :8100
                                              | Payment :8101
                                              ` Notification :8102
Eureka :8761; isolated Capstone MySQL :3310; isolated Kafka :9093
```

```mermaid
flowchart LR
  Browser[React + TypeScript browser app] -->|same-origin /api| Gateway[Spring Cloud API Gateway :8088]
  Gateway --> Eureka[Eureka Discovery :8761]
  Gateway --> Auth[AuthService :8096]
  Gateway --> Farmer[FarmerService :8097]
  Gateway --> Product[ProductService :8098]
  Gateway --> Inventory[InventoryService :8099]
  Gateway --> Order[OrderService :8100]
  Gateway --> Payment[PaymentService :8101]
  Gateway --> Notification[NotificationService :8102]
  Auth --> DB1[(agri_auth)]
  Farmer --> DB2[(agri_farmer)]
  Product --> DB3[(agri_product)]
  Inventory --> DB4[(agri_inventory)]
  Order --> DB5[(agri_order)]
  Payment --> DB6[(agri_payment)]
  Notification --> DB7[(agri_notification)]
  Order <--> Kafka[(Isolated Kafka :9093)]
  Inventory <--> Kafka
  Payment <--> Kafka
  Notification <--> Kafka
```

Each service owns its schema. Cross-service IDs in product, inventory, and order records are references carried by API/event data; there are no cross-schema foreign keys. The sample service is a foundation/demo module and is not required for the marketplace workflows.

### Database ER diagram

```mermaid
erDiagram
  AUTH_USERS ||--o{ AUTH_USER_ROLES : has
  AUTH_USERS ||--o{ AUTH_REFRESH_TOKENS : receives
  AUTH_USERS ||--o| FARMER_PROFILES : owns
  PRODUCT_CATEGORIES ||--o{ PRODUCTS : classifies
  INVENTORY_STOCK ||--o{ RESERVATION_LINES : reserves
  STOCK_RESERVATIONS ||--|{ RESERVATION_LINES : contains
  CUSTOMER_ORDERS ||--|{ ORDER_LINES : contains
  CUSTOMER_ORDERS ||--o{ ORDER_STATUS_HISTORY : records
  CUSTOMER_ORDERS ||--o| SANDBOX_PAYMENTS : has_result
  NOTIFICATIONS }o--o| CUSTOMER_ORDERS : may_reference
  CART_ITEMS }o--|| AUTH_USERS : belongs_to
  CUSTOMER_ORDERS }o--|| AUTH_USERS : placed_by
  NOTIFICATIONS }o--|| AUTH_USERS : delivered_to

  AUTH_USERS {
    bigint id PK
    string email UK
    string password_hash
  }
  AUTH_USER_ROLES {
    bigint user_id FK
    string role
  }
  AUTH_REFRESH_TOKENS {
    bigint id PK
    bigint user_id FK
    string token_hash
    datetime expires_at
  }
  AUTH_REVOKED_ACCESS_TOKENS {
    string token_id PK
    datetime expires_at
  }
  FARMER_PROFILES {
    bigint id PK
    bigint user_id UK
    string farm_name
    string location
  }
  PRODUCT_CATEGORIES {
    bigint id PK
    string name UK
  }
  PRODUCTS {
    bigint id PK
    bigint farmer_id
    bigint category_id FK
    decimal price
    string sku
  }
  INVENTORY_STOCK {
    bigint id PK
    bigint product_id UK
    int quantity_on_hand
    int reserved_quantity
    bigint version
  }
  STOCK_RESERVATIONS {
    bigint id PK
    bigint order_id
    string status
  }
  RESERVATION_LINES {
    bigint id PK
    bigint reservation_id FK
    bigint product_id
    int quantity
  }
  CART_ITEMS {
    bigint id PK
    bigint user_id
    bigint product_id
    int quantity
    decimal unit_price
  }
  CUSTOMER_ORDERS {
    bigint id PK
    bigint user_id
    string status
    decimal total
  }
  ORDER_LINES {
    bigint id PK
    bigint order_id FK
    bigint product_id
    int quantity
    decimal unit_price
  }
  ORDER_STATUS_HISTORY {
    bigint id PK
    bigint order_id FK
    string status
    datetime occurred_at
  }
  SANDBOX_PAYMENTS {
    bigint id PK
    bigint order_id UK
    string status
    decimal amount
  }
  NOTIFICATIONS {
    bigint id PK
    bigint user_id
    string event_id UK
    boolean is_read
  }
```

`event_outbox` and `processed_events` are service-local reliability tables and are omitted from the business-entity diagram. Revoked access-token identifiers are persisted in `agri_auth` without a user foreign key. The database boundaries and full migration definitions are in [`Backend`](Backend/README.md).

## Windows setup and run

Use PowerShell. Requirements: Docker Desktop, JDK 21, Maven 3.9.9, Node.js 20.19+ or 22.12+, and npm. The backend and Compose files are in `Backend/`; the frontend is in `Frontend/`. The Wipro lab database and Kafka broker are not used.

1. Prepare local backend settings once. Keep `.env` private and use unique local values; `.env.example` contains placeholders only.

```powershell
$wtnRoot = Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises'
Set-Location (Join-Path $wtnRoot 'Capstone_Project\Backend')
if (-not (Test-Path .env)) { Copy-Item .env.example .env }
notepad .env
```

2. Start the existing isolated containers without recreating them, then check health.

```powershell
docker compose start
docker compose ps
```

For a first-ever local setup where the Capstone containers have not yet been created, the one-time initialization command is `docker compose up -d --wait` from `Backend`. It is not needed for this verified setup.

3. Build and test the complete reactor with JDK 21 and the cached Maven 3.9.9 executable. `verify` creates the runnable service jars under each module's `target` folder; it does not need to install artifacts into the user Maven cache.

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$mvnCmd = Get-ChildItem -Path "$env:USERPROFILE\.m2\wrapper\dists\apache-maven-3.9.9\*\bin\mvn.cmd" -File | Select-Object -First 1
Set-Location (Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Backend')
& $mvnCmd.FullName -B verify
```

4. In separate PowerShell terminals, change to Backend and run the packaged jars. Each service loads `Backend\.env` from its working directory. Start Eureka first, the business services next, and Gateway last. Example commands:

```powershell
$backend = Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Backend'
Set-Location $backend
java -jar .\discovery-server\target\discovery-server-0.1.0-SNAPSHOT.jar
```

Run one command per terminal for the remaining services:

```powershell
java -jar .\auth-service\target\auth-service-0.1.0-SNAPSHOT.jar
java -jar .\farmer-service\target\farmer-service-0.1.0-SNAPSHOT.jar
java -jar .\product-service\target\product-service-0.1.0-SNAPSHOT.jar
java -jar .\inventory-service\target\inventory-service-0.1.0-SNAPSHOT.jar
java -jar .\order-service\target\order-service-0.1.0-SNAPSHOT.jar
java -jar .\payment-service\target\payment-service-0.1.0-SNAPSHOT.jar
java -jar .\notification-service\target\notification-service-0.1.0-SNAPSHOT.jar
java -jar .\api-gateway\target\api-gateway-0.1.0-SNAPSHOT.jar
```

5. In another PowerShell terminal run the frontend:

```powershell
Set-Location (Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Frontend')
npm ci
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` to `http://localhost:8088`. Stop application processes with Ctrl+C. `docker compose stop` from Backend stops only the isolated Capstone containers and retains their volumes.

## API and OpenAPI

Gateway base URL: `http://localhost:8088`. Swagger UI: `http://localhost:8088/swagger-ui.html`. OpenAPI documents are available at `/api/auth/v3/api-docs`, `/api/farmers/v3/api-docs`, `/api/products/v3/api-docs`, `/api/inventory/v3/api-docs`, `/api/orders/v3/api-docs`, `/api/payments/v3/api-docs`, and `/api/notifications/v3/api-docs`.

Implemented API areas include registration/login/refresh/logout and role checks; farmer profiles; categories and product CRUD/search/images; inventory stock and reservations; customer cart and checkout; order history/status; sandbox payment outcomes; and persisted notifications/read status. Endpoints not currently provided include customer profile editing, general user listing/account administration, farmer-scoped received-order and sales-report APIs, and Admin order-state/cancellation operations. The frontend labels the affected profile, farmer order inbox/report, and unavailable administration functionality as informational; no fake data is shown. Some backend APIs, such as direct notification reads, are intended for signed-in services/clients rather than anonymously accessible routes.

Payments are sandbox simulations only. No card number or CVV is collected or stored.

## Roles and permissions

| Role | Main allowed operations |
| --- | --- |
| Public | Browse/search products and categories; register as Farmer or Customer; log in |
| FARMER | Create/read/update own farm profile; create and manage own products/images; create/read/update own stock; receive own notifications |
| CUSTOMER | Manage own cart; check out; read own orders/payments/notifications; mark own notifications read |
| ADMIN | Manage categories; oversee Farmer profiles/products/stock; list orders and monitor sandbox payments; create another Admin through protected AuthService endpoint |

All private APIs require a valid bearer access JWT. Farmer product, profile, and stock operations enforce owner identity; Admin access is explicit. Public registration rejects the `ADMIN` role. The current backend does not provide general user listing, customer profile editing, farmer-specific received-order/sales-report APIs, or order cancellation/state override; related frontend areas are informational and documented as such.

## Kafka checkout event flow

```mermaid
sequenceDiagram
  participant C as Customer
  participant O as OrderService
  participant I as InventoryService
  participant P as PaymentService
  participant N as NotificationService
  participant K as Kafka
  C->>O: Checkout (sandbox outcome)
  O->>O: Save order + orders.placed outbox row atomically
  O->>K: orders.placed
  K->>I: reserve all lines under stock locks
  I->>I: Save reservation + inventory.reserved/rejected outbox
  I->>K: inventory.reserved or inventory.rejected
  K->>O: reservation result
  O->>O: Save payments.requested in outbox
  O->>K: payments.requested
  K->>P: Process sandbox outcome
  P->>P: Save payment + payments.succeeded/failed outbox
  P->>K: payments.succeeded or payments.failed
  K->>O: Update order and status history
  K->>I: Fulfill successful reservation or release failed reservation
  O->>O: Save orders.status outbox row with status transition
  O->>K: orders.status
  K->>N: Persist order notification and read state
  I->>K: inventory.low-stock
  K->>N: Persist Farmer stock alert
```

Outbox publishers provide at-least-once delivery. If Kafka acknowledges but the SQL publication mark does not commit, an event can be sent again; consumer event-ID idempotency handles duplicate delivery. Failed consumer handling uses configured retries and dead-letter topics.

## Configuration reference

Copy `Backend/.env.example` to the ignored `Backend/.env` and provide unique local values for placeholders. Never commit or paste `.env` values into reports. Compose binds only the isolated Capstone MySQL and Kafka ports to loopback. `Frontend/.env.example` has only the optional `VITE_API_BASE_URL`; leave it empty for the documented Vite proxy.

| Variable | Purpose | Example/default behavior |
| --- | --- | --- |
| `AGRI_MYSQL_ROOT_PASSWORD` | Local isolated MySQL root password | Set a unique local secret |
| `AGRI_MYSQL_USER`, `AGRI_MYSQL_PASSWORD` | Capstone service DB account | `agri_app`; set a unique password |
| `AUTH_JWT_SECRET` | JWT signing key | At least 32 random bytes; keep private |
| `AUTH_JWT_ISSUER` | JWT issuer claim | `agriculture-marketplace-auth` |
| `AUTH_ACCESS_TOKEN_TTL` | Access-token lifetime | `PT15M` |
| `AUTH_REFRESH_TOKEN_TTL` | Refresh-cookie lifetime | `P14D` |
| `AUTH_REFRESH_COOKIE_SECURE` | Require HTTPS/Secure cookie | `true` |
| `AUTH_REFRESH_COOKIE_NAME` | Refresh cookie name | `agri_refresh` |
| `AUTH_ADMIN_BOOTSTRAP_ENABLED` | Opt-in first local Admin creation | `false`; enable only for initial setup |
| `AUTH_ADMIN_EMAIL`, `AUTH_ADMIN_FULL_NAME`, `AUTH_ADMIN_PASSWORD` | Bootstrap Admin inputs | Placeholder values in example; set local values only |
| `EUREKA_SERVER_URL` | Service discovery address | `http://localhost:8761/eureka/` |
| `DISCOVERY_SERVER_PORT`, `API_GATEWAY_PORT`, `AUTH_SERVICE_PORT`, `FARMER_SERVICE_PORT`, `PRODUCT_SERVICE_PORT`, `INVENTORY_SERVICE_PORT`, `ORDER_SERVICE_PORT`, `PAYMENT_SERVICE_PORT`, `NOTIFICATION_SERVICE_PORT`, `SAMPLE_SERVICE_PORT` | HTTP port overrides | Defaults: `8761`, `8088`, `8096`–`8102`, and sample `8095` |
| `AUTH_DB_HOST`, `AUTH_DB_PORT`, `AUTH_DB_NAME`, `FARMER_DB_HOST`, `FARMER_DB_PORT`, `PRODUCT_DB_HOST`, `PRODUCT_DB_PORT`, `INVENTORY_DB_HOST`, `INVENTORY_DB_PORT`, `ORDER_DB_HOST`, `ORDER_DB_PORT`, `PAYMENT_DB_HOST`, `PAYMENT_DB_PORT`, `NOTIFICATION_DB_HOST`, `NOTIFICATION_DB_PORT` | Per-service DB connection overrides | Host `localhost`, isolated port `3310`; each service retains its own schema |
| `PRODUCT_IMAGE_MAX_BYTES` | Upload limit | `5242880` (5 MiB) |
| `KAFKA_BOOTSTRAP_SERVERS` | Isolated broker address | `localhost:9093` |
| `EUREKA_SERVER_URL` | Discovery endpoint | `http://localhost:8761/eureka/` |
| `VITE_API_BASE_URL` | Optional frontend API base override | Empty uses Vite `/api` proxy |

The Compose process uses `MYSQL_ROOT_PASSWORD`, `MYSQL_USER`, and `MYSQL_PASSWORD` inside its container, sourced from the `AGRI_MYSQL_*` entries in `.env`. Service database names default to `agri_auth`, `agri_farmer`, `agri_product`, `agri_inventory`, `agri_order`, `agri_payment`, and `agri_notification`. The application defaults in each service `application.yml` and `Backend/.env.example` are authoritative.

## Stop services

Press Ctrl+C in each service and Vite terminal. To stop only the isolated Capstone containers while retaining all database and Kafka data:

```powershell
Set-Location (Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Backend')
docker compose stop
```

## Final submission status

**Ready for review.** The complete backend reactor passed with JDK 21 and Maven 3.9.9: 12 modules, 30 tests, no failures/errors/skips. Frontend lint, 8 tests, production build, and dependency audit passed. Live checks covered service health and discovery, Gateway routes, token rotation/revocation, role enforcement, Farmer/product/stock setup, Customer cart and both sandbox outcomes, inventory settlement, notifications, and published outbox events. The nine screenshots resolve and were visually reviewed; several retain historical demo data.

The supported API gaps and technical limitations are documented below. Phase 7 verification records remain in isolated Capstone schemas because there is no supported deletion workflow for accounts and completed orders. No lab files or lab infrastructure were changed. The commit is local and has not been pushed.

## Security and reliability

Passwords use BCrypt. Access JWTs remain in browser memory; refresh tokens are sent only through a Secure, HttpOnly, SameSite=Strict cookie and stored in the database as hashes. Logout revokes the refresh token and presented access token. Public registration permits FARMER and CUSTOMER; Admin creation is protected. Service endpoints enforce role and resource ownership. Development uses the Vite same-origin `/api` proxy; production cross-origin deployment needs explicit trusted credentialed CORS and HTTPS.

OrderService, InventoryService, and PaymentService write local outbox rows in the same SQL transaction as domain changes. Publishers retry with capped exponential backoff. A Kafka acknowledgement followed by a failed database mark can cause redelivery; event-ID idempotency and consumer retry/DLT handling address this at-least-once delivery. This is not distributed exactly-once delivery.

## Verification

- **Backend:** `mvn -B verify` passed on 2026-12-30 across 12 modules with 30 tests, 0 failures, 0 errors, and 0 skipped. H2 is used by automated tests; live isolated MySQL/Kafka workflows were also checked.
- **Frontend:** lint, 8 Vitest tests, TypeScript/Vite production build, and `npm audit --audit-level=low` passed; audit reported 0 vulnerabilities.
- **Live:** Eureka, Gateway, and all eight marketplace services were healthy. Registration/login, refresh rotation, logout revocation, role denial, farmer/product/stock setup, cart, sandbox success/failure orders, inventory fulfillment/release, notifications, and outbox publication worked through the Gateway.
- **Screenshots:** all nine existing captures were reviewed and their links resolve.

![Public landing page](Frontend/screenshots/00-landing.png)
![Customer dashboard](Frontend/screenshots/01-customer-dashboard.png)
![Marketplace](Frontend/screenshots/02-customer-marketplace.png)
![Customer orders](Frontend/screenshots/03-customer-orders.png)
![Farmer dashboard](Frontend/screenshots/04-farmer-dashboard.png)
![Farmer inventory](Frontend/screenshots/05-farmer-inventory.png)
![Admin dashboard](Frontend/screenshots/06-admin-dashboard.png)
![Admin categories](Frontend/screenshots/07-admin-categories.png)
![Admin payment monitoring](Frontend/screenshots/08-admin-payments.png)

## Known limitations

- MySQL 8.4 produces a Flyway compatibility warning because the installed release reports testing through MySQL 8.1; migrations and schema validation succeeded.
- The backend does not expose general user listing, customer profile editing, farmer received-order/sales-report APIs, or Admin order cancellation/state override. Related frontend areas are informational and do not show fabricated data.
- Live verification data remains in isolated Capstone schemas because no supported cleanup workflow exists for accounts and completed orders.
- Frontend component tests mock Axios at the network boundary; live Gateway workflows were separately exercised.

## Build and test commands

Backend (from `Backend`): `mvn -B verify`. Frontend (from `Frontend`):

```powershell
npm run lint
npm test
npm run build
npm audit
```