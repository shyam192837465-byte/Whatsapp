# Service Port Map

All components run directly on `localhost` without Docker. Browser requests from `/web-ui` go through the API Gateway on port `8000`, which routes `/api/*` traffic to the 18 mini-microservices on ports `8081–8098`.

## API Gateway

| Port | Component | Base URL | Responsibility |
| :--- | :--- | :--- | :--- |
| `8000` | `gateway` | `http://localhost:8000` | Single entry point routing `/api/*` requests to services `8081–8098` |

## Mini-Microservices (`8081–8098`)

| Port | Service | Group | Gateway Routes | Responsibility & Dependencies |
| :--- | :--- | :--- | :--- | :--- |
| `8081` | `register-service` | Identity & Admin | `/api/register` | Sign-up; checks age limits via `8084` |
| `8082` | `login-service` | Identity & Admin | `/api/login`, `/api/login/verify` | Credential check and token/session verification |
| `8083` | `profile-service` | Identity & Admin | `/api/profile/me` | Read/update display name, age, and region/org tag |
| `8084` | `rule-config-service` | Identity & Admin | `/api/rules` | Live limits (`minGroupSize`, `maxGroupSize`, `minAge`, `maxAge`, `maxImageMB`, `maxCallUsers`) |
| `8085` | `feature-flag-service` | Identity & Admin | `/api/flags` | Live feature toggles (`locationEnabled`, `photosEnabled`, `expensesEnabled`, `callsEnabled`, `eventsEnabled`) |
| `8086` | `report-service` | Identity & Admin | `/api/reports` | Submit, list, and resolve user/group abuse reports |
| `8087` | `group-crud-service` | Groups & Events | `/api/groups/*` | Create group, view details, transfer ownership |
| `8088` | `membership-service` | Groups & Events | `/api/members/*` | Invite links, join/leave, remove member; enforces size/age rules via `8084` |
| `8089` | `event-service` | Groups & Events | `/api/events/*` | Create and list group events; checks `eventsEnabled` via `8085` |
| `8090` | `rsvp-service` | Groups & Events | `/api/rsvp/*` | Record yes/no/maybe RSVPs; triggers event reminders via `8098` |
| `8091` | `expense-service` | Expenses | `/api/expenses/*` | Add/list expenses (equal, exact, %) in integer paise/cents; checks `expensesEnabled` via `8085` |
| `8092` | `settlement-service` | Expenses | `/api/settlements/*` | Calculate net balances, simplify debts, mark settled |
| `8093` | `live-location-service` | Location & Media | `/api/live-location/*` | Time-bound live coordinates stream, fetch active, and stop-sharing |
| `8094` | `pin-location-service` | Location & Media | `/api/pins/*` | Drop, view, and clear map pins; checks `locationEnabled` via `8085` |
| `8095` | `image-upload-service` | Location & Media | `/api/uploads/*` *(TBD)* | Upload photos locally; checks `photosEnabled` (`8085`) and `maxImageMB` (`8084`) |
| `8096` | `album-service` | Location & Media | `/api/album/*` | Generate thumbnails, list group album, download originals |
| `8097` | `call-room-service` | Calls & Alerts | `/api/calls/*` | Start/join/leave calls; enforces `callsEnabled` (`8085`) & `maxCallUsers` (`8084`), alerts via `8098` |
| `8098` | `ring-notification-service` | Calls & Alerts | `/api/notifications/*` *(TBD)* | Live incoming-call ringing and event alerts (SSE/WebSocket/polling) |

## Conventions

- **Health Endpoint:** Every service (and the gateway) exposes `GET /health` returning `{"status":"ok"}`.
- **Single-Port Rule:** Do not reuse or shift assigned ports; update `gateway` routing if a service adds new `/api/*` subpaths.
- **Live Rule Checks:** Services call `8084` (`rule-config-service`) and `8085` (`feature-flag-service`) on request time so rule/flag updates apply without restarts.
