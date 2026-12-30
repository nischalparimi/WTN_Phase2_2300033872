# GoodHarvest Agriculture Marketplace — Demo Guide

## Before the demo

1. Follow the Windows setup in [`README.md`](README.md). Start the existing isolated Capstone containers and all backend services, then start Vite.
2. Confirm Gateway health at `http://localhost:8088/actuator/health`, Eureka at `http://localhost:8761`, and the UI at `http://localhost:5173`.
3. Use a fresh Farmer and Customer account for a clean walkthrough. Completed orders and accounts have no deletion workflow, so demo actions create persistent records in the isolated Capstone databases.
4. For Admin screens, use the local Admin provisioned through the protected bootstrap procedure. Never display the private `.env` or its credential fields.
5. Use only the checkout’s explicit sandbox outcome selector. The application does not accept card numbers or CVVs.

## Suggested 12–15 minute walkthrough

### 1. Introduce the marketplace

Open the landing page and explain that GoodHarvest connects local farmers and customers. Point out the public marketplace, product details, search and filters. Show that the React app calls the Gateway through the same-origin `/api` Vite proxy.

### 2. Register a Farmer and create a farm profile

1. Select **Join our table** / registration and choose **Farmer**. Public registration permits Farmer and Customer only.
2. Sign in and open the Farmer workspace.
3. Create a profile with farm name, location, address, contact, and description. Open the profile again to show the saved record.
4. Explain that AuthService owns identity and roles, while FarmerService owns the profile in `agri_farmer`.

### 3. List a product and add stock

1. Open **My products** and create a product with a category, name, description, price, unit, and SKU.
2. Optionally upload a JPEG, PNG, or WebP image within the configured upload limit.
3. Open **Inventory**, create stock for the product, and set quantity and low-stock threshold.
4. Show the on-hand, reserved, and available quantities. Explain that ProductService owns catalogue data and InventoryService is authoritative for stock.

### 4. Register a Customer and shop

1. Register a separate **Customer** account and sign in.
2. Open **Marketplace**. Search by name and use category/price filters and sorting.
3. Add the Farmer’s product to the cart, change quantity, and show the cart total.
4. Explain that prices are read from ProductService when adding items and totals use `BigDecimal` in the backend.

### 5. Checkout with sandbox success

1. In checkout, explicitly select **Sandbox success** and submit.
2. Refresh/open **My orders** until the asynchronous status reaches `PAID`.
3. Open order tracking and show status history, payment result, and the corresponding notification.
4. Return to Farmer inventory and show that the successful reservation was fulfilled and stock decreased.

### 6. Checkout with sandbox failure

1. Add another item and choose **Sandbox failure**. State clearly that this is a simulation.
2. Track the order until it reaches `PAYMENT_FAILED`.
3. Show that InventoryService released the reservation and the available stock was restored.
4. Show the persisted failure/status notification and its read-state action.

### 7. Show Admin operations

1. Sign out and sign in with the locally provisioned Admin account.
2. Show Farmer profile oversight, category management, product management, all-order viewing, and read-only sandbox payment monitoring.
3. Explain that Admin is never a public registration choice. Existing backend API gaps (general user listing, order cancellation/state override, and sales reporting) are documented and the related frontend areas remain informational.

### 8. Close with architecture and reliability

Show Eureka and the Gateway Swagger UI. Explain that each service owns its own MySQL schema. Order, Inventory, and Payment persist event outbox rows in the same transaction as domain changes. Kafka delivery is at-least-once; consumers deduplicate by event ID, and failed processing uses retry and dead-letter handling. Mention that sandbox payment never handles card details.

## Demo troubleshooting

- **Service route unavailable:** wait for the service to register with Eureka, then retry. Check the service health endpoint and Gateway health.
- **Database connection error:** confirm the isolated Compose services are running with `docker compose ps` from `Backend`; do not use or restart Wipro lab infrastructure.
- **Cookie/session issue:** use the documented same-origin Vite proxy and keep the backend `AUTH_REFRESH_COOKIE_SECURE=true`. A production deployment must use HTTPS.
- **Order still processing:** checkout is asynchronous. Refresh the order page after a short wait and check Kafka/service health before submitting another checkout.
- **Do not clean up by deleting database rows:** completed verification and demo data is retained because the supported application API has no deletion workflow for accounts/orders.
