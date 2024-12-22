# Nexora CRM: Customer Relationship Management

A traditional three-tier CRM system.

- **Backend:** Java 17, Spring Boot 3.2 (controller → service → repository → data store), Spring Security, Bean Validation, Spring Mail, Lombok, OpenPDF
- **Database:** Firebase Cloud Firestore via the Firebase Admin SDK (falls back to an in-memory store when no credentials are set)
- **Frontend:** React 18 + Vite, React Router, Axios; Vitest for tests
- **Deployment:** Docker images (Spring Boot jar, nginx for the web app) and docker-compose; Cloud Run guide in DEPLOY.md

## Modules

| Group | Module | REST endpoint |
|---|---|---|
| Customers | Accounts | `/api/accounts` |
| Customers | Contacts | `/api/contacts` |
| Sales | Leads | `/api/leads` |
| Sales | Deals | `/api/deals` |
| Engagement | Activities | `/api/activities` |
| Marketing | Campaigns | `/api/campaigns` |
| Service | Support Tickets | `/api/tickets` |
| Administration | Users (admin only) | `/api/users` |
| — | Dashboard | `/api/dashboard` |

Every module endpoint supports:

- `GET ?q=&page=&size=&sort=&dir=`: search, sort and page
- `GET /export.csv?q=`: CSV download
- `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`

Records link to each other by id (for example a sales order's `customerId`). The service checks that the linked record exists and stores its display name next to the id (`customerName`) for fast tables and search.

