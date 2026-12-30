# GoodHarvest Agriculture Marketplace Frontend

React 18, TypeScript, Vite, Tailwind CSS, React Router, Axios, Context API, and Lucide icons. The UI uses the existing API Gateway contracts and does not embed demo records or dashboard totals.

## Run on Windows

Requirements: Node.js `20.19+` or `22.12+` and npm. Start the isolated Capstone backend services and API Gateway first. Gateway listens on `http://localhost:8088`.

```powershell
Set-Location (Join-Path $env:USERPROFILE 'OneDrive\Desktop\Wipro\WTN-FullStack-Lab-Exercises\Capstone_Project\Frontend')
Copy-Item .env.example .env -ErrorAction SilentlyContinue
npm ci
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` requests to Gateway at port 8088 to avoid a browser cross-origin configuration change. Set `VITE_API_BASE_URL` only when the API is available at a different same-origin or CORS-enabled URL. Production hosting must route `/api` to the existing Gateway.

## Available workflows

- Public landing, About, searchable marketplace, product details, login, and Farmer or Customer registration.
- Shared authenticated workspaces with role-aware navigation and route protection. Access tokens stay in memory and Axios attaches them to API requests. Refresh tokens are never visible to JavaScript: AuthService rotates a Secure, HttpOnly, SameSite=Strict cookie at startup or after a 401. Logout revokes the cookie and current access token, then clears in-memory state.
- Customers: cart quantity changes/removal, checkout, explicit sandbox success/failure selection, order history and tracking, payment result, account identity, and persistent notification read status.
- Farmers: farm profile CRUD, own product search/catalog, product create/edit/delete and validated image upload, inventory stock creation/update, and actual catalog/stock metrics.
- Admins: farmer profile listing, categories CRUD, product management, all-order view, inventory access, and read-only sandbox payment monitoring.
- Product search, category and price filters, sorting, and server pagination use ProductService query parameters.
- Loading, empty, validation, success, and API error states are rendered from the actual request lifecycle.

## Current backend contract limits

The existing backend does not expose customer profile editing, general user listing/account administration, Farmer-scoped received orders, farmer sales reporting, or Admin order-state/cancellation APIs. These pages identify unavailable operations and do not show fabricated values. Farmer order inbox and sales report, customer profile editing, and unavailable user/order administration actions remain informational until those backend endpoints exist. Admin category and product management, all-order viewing, and payment monitoring use implemented APIs.

## Verification commands

```powershell
npm run lint
npm test
npm run build
npm run preview
```

Eight frontend tests passed across 2 test files. They cover role checks, public entry, protected cart navigation, registration role choices, a Customer cart-to-sandbox-order path, Farmer profile update, and Admin farmer-profile removal. Workflow component tests mock Axios at the boundary. Live Gateway workflow verification requires the isolated MySQL/Kafka infrastructure and backend services to be running. The nine existing screenshots are in `screenshots/`, resolve from the Capstone root README, and were visually reviewed. They show the landing page, Customer dashboard/marketplace/orders, Farmer dashboard/inventory, and Admin dashboard/categories/payment monitoring. Some captures are from earlier Phase 5/6 walkthroughs and visibly retain their historical demo records; they were not edited in this submission pass.

## Environment

`.env.example` contains only the optional Gateway base URL setting. No credentials, JWT secrets, payment card data, or CVVs are stored by the frontend. The browser and Gateway use the Vite same-origin `/api` proxy; cross-origin hosting requires explicit trusted credentialed CORS configuration and HTTPS for the Secure refresh cookie.

## Related guides

- [`../DEMO_GUIDE.md`](../DEMO_GUIDE.md) — walkthrough for Farmer, Customer, and Admin flows.
- [`../README.md`](../README.md) — project architecture and submission status.
