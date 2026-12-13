# Whats_app

A group-first web application where friend groups plan trips, share live locations and photos, split expenses, schedule events, and start group calls in one place—backed by dynamic admin rules and an 18 mini-microservice architecture.

---

## Project Goals

- **Learn Microservices Hands-On:** Practice breaking a product into 18 small, single-responsibility services communicating over HTTP/JSON behind a single API Gateway.
- **Keep Setup Simple (No Docker Required):** Every service runs directly on `localhost` on its assigned port so anyone can start, test, and debug it in seconds.
- **Practice Real-World Git Workflows:** Use short-lived feature branches, Pull Requests (PRs), peer reviews, and atomic commits linked to `todo.txt`.
- **Open, Language-Agnostic Task Board:** Any teammate can pick any open `[ ]` task in `todo.txt` and build it in their preferred backend stack as long as it follows the agreed port and JSON contract.

---

## Repository Structure

```text
whats_app/
├── gateway/          # Single entry point (Port 8000) routing /api/* to services
├── services/         # 18 independent mini-microservices (Ports 8081–8098)
├── web-ui/           # Responsive web frontend (HTML/JS or SPA)
├── docs/             # Port map, API contracts, and notes
├── requirements.txt  # Project scope, service catalog, and acceptance rules
├── todo.txt          # Open task board updated with every PR commit
└── README.md         # You are here