<div align="center">

# WeekPulse

### Plan the week. Focus today. Review what moved.

A secure full-stack study planner that turns weekly goals into focused subjects, dated tasks, measurable progress, and useful reflections.

[![CI](https://github.com/SHREYA-G-AMIN/WeekPulse/actions/workflows/ci.yml/badge.svg)](https://github.com/SHREYA-G-AMIN/WeekPulse/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![React](https://img.shields.io/badge/React-19-61DAFB?logo=react&logoColor=0B1723)
![Javalin](https://img.shields.io/badge/Javalin-5-5C2D91)
![SQLite](https://img.shields.io/badge/SQLite-3-003B57?logo=sqlite&logoColor=white)
![License](https://img.shields.io/badge/license-not%20specified-lightgrey)

[Features](#-features) · [Architecture](#-architecture) · [Run locally](#-run-locally) · [API](#-api-overview) · [Deploy](#-deployment)

</div>

---

## Overview

WeekPulse helps students answer three questions without turning productivity into another complicated system:

1. **What can I realistically complete this week?**
2. **What should I focus on today?**
3. **How much progress did I actually make?**

Users create a weekly hour goal, distribute that capacity across subjects, break subjects into dated tasks, and track completed work through a focused dashboard. At the end of the week, WeekPulse summarizes the outcome and provides space for reflection.

## ✨ Features

| Area | What WeekPulse provides |
| --- | --- |
| **Weekly planning** | Date-range planning, total study-hour targets, and daily capacity guidance |
| **Subject workspace** | Hour allocation, progress tracking, editing, and cascading deletion |
| **Task management** | Dated tasks with estimates, completion, editing, and deletion |
| **Today view** | A distraction-free list of tasks scheduled for a selected day |
| **Progress dashboard** | Completed hours, completion percentage, and task-level progress |
| **Study streaks** | Current and longest streak based on completed work |
| **Weekly review** | Planned vs. completed hours, task totals, best-performing subject, and reflections |
| **Authentication** | BCrypt password hashing and expiring server-managed sessions |
| **Account recovery** | Random, expiring, single-use password-reset tokens stored only as hashes |
| **Demo mode** | Optional idempotent seed account with realistic sample plans and tasks |

The interface is responsive, keyboard-friendly, and includes purposeful animation with reduced-motion support.

## 🧭 User journey

```mermaid
flowchart LR
    A[Create account] --> B[Plan the week]
    B --> C[Add subjects]
    C --> D[Schedule tasks]
    D --> E[Focus today]
    E --> F[Track progress]
    F --> G[Review the week]
```

## 🏗 Architecture

```mermaid
flowchart TD
    UI[React interface] --> API[Axios API client]
    API --> AUTH[Javalin routes + auth middleware]
    AUTH --> DAO[DAO and service layer]
    DAO --> DB[(SQLite database)]
```

- **Frontend:** renders workflows, manages form state, provides optimistic feedback, and attaches the session token to protected requests.
- **Backend:** validates requests, authenticates sessions, enforces resource ownership, applies business rules, and returns JSON.
- **Persistence:** DAO classes use JDBC and parameterized SQL to keep database operations separate from HTTP routes.

## 🧰 Tech stack

| Layer | Technologies |
| --- | --- |
| Frontend | React 19, React Router, Axios, CSS |
| Backend | Java 17, Javalin 5, JDBC |
| Database | SQLite |
| Security | BCrypt, opaque server sessions, SHA-256 reset-token storage |
| Build | npm, Maven Shade |
| Delivery | GitHub Actions, Docker, Render Blueprint |

## 🗃 Data model

```mermaid
erDiagram
    USERS ||--o{ SESSIONS : owns
    USERS ||--o{ WEEKLY_PLANS : creates
    USERS ||--o{ STREAKS : tracks
    USERS ||--o{ PASSWORD_RESET_TOKENS : requests
    WEEKLY_PLANS ||--o{ SUBJECTS : contains
    WEEKLY_PLANS ||--o| WEEKLY_REVIEW : produces
    SUBJECTS ||--o{ SUBTOPICS : contains
```

Foreign keys use cascade deletion, while backend ownership checks prevent users from accessing another user's plans, subjects, or tasks by changing a URL identifier.

## 🚀 Run locally

### Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 20+
- npm 10+

### 1. Clone the repository

```bash
git clone https://github.com/SHREYA-G-AMIN/WeekPulse.git
cd WeekPulse
```

### 2. Start the backend

```bash
cd Backend
cp .env.example .env
mvn clean package
java -jar target/weekpulse.jar
```

The API runs at `http://localhost:7070`.

> Java does not automatically load `.env` files. Export the values in your shell or configure them through your IDE when you need to override the defaults.

### 3. Start the frontend

Open another terminal:

```bash
cd frontend
cp .env.example .env
npm install
npm start
```

The application runs at `http://localhost:3000`.

## ⚙️ Environment variables

### Backend

| Variable | Required | Default | Description |
| --- | --- | --- | --- |
| `PORT` | No | `7070` | API port |
| `FRONTEND_URL` | No | `http://localhost:3000` | Allowed frontend origin and reset-link base URL |
| `DATABASE_PATH` | No | `weekpulse.db` | SQLite database path |
| `DEMO_NAME` | No | `WeekPulse Demo` | Optional seeded account name |
| `DEMO_EMAIL` | No | - | Optional seeded account email |
| `DEMO_PASSWORD` | No | - | Optional demo password; minimum 8 characters |

### Frontend

| Variable | Required | Description |
| --- | --- | --- |
| `REACT_APP_API_URL` | Yes in production | Public backend URL |

Demo data is created only when both `DEMO_EMAIL` and `DEMO_PASSWORD` are configured and the email does not already exist.

## 🔌 API overview

All endpoints except health checks and authentication require an `Authorization: Bearer <token>` header.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/health` | Service health check |
| `POST` | `/user/signup` | Create an account |
| `POST` | `/user/login` | Sign in and create a session |
| `POST` | `/user/logout` | End the current session |
| `POST` | `/user/forgot-password` | Request a password-reset link |
| `POST` | `/user/reset-password` | Set a new password using a reset token |
| `GET/POST/PUT/DELETE` | `/weekly-plan` | Manage weekly plans |
| `GET/POST/PUT/DELETE` | `/subjects` | Manage plan subjects |
| `GET/POST/PUT/DELETE` | `/subtopics` | Manage dated tasks |
| `GET` | `/today` | Fetch tasks for a selected date |
| `GET/PUT` | `/weekly-review/{planId}` | Read metrics and save a reflection |
| `GET` | `/streak/{userId}` | Fetch current and longest streaks |

## 🔐 Security

- Passwords are salted and hashed with **BCrypt**.
- Protected routes derive the user identity from an expiring server-side session.
- Nested ownership checks secure plans, subjects, and tasks.
- Reset tokens contain 256 bits of randomness and expire after 30 minutes.
- Only the SHA-256 reset-token hash is stored in the database.
- Reset tokens are single-use, and successful recovery invalidates existing sessions.
- Password-reset requests do not reveal whether an email is registered.

> The current reset-link adapter writes recovery URLs to backend logs for local and demo environments. Connect `ResetLinkService` to an explicitly approved transactional email provider before a public production launch.

## 🧪 Quality checks

GitHub Actions runs on pushes and pull requests:

```bash
# Frontend
npm ci
npm test -- --watchAll=false
npm run build

# Backend
mvn --batch-mode clean package
```

## ☁️ Deployment

The included [`render.yaml`](./render.yaml) defines:

- a Docker-based Java API;
- a persistent 1 GB disk for SQLite;
- a React static site with SPA rewrites;
- health checks and CI-gated deployments; and
- optional demo-account configuration.

In Render, create a **Blueprint**, connect the repository, and configure:

- `FRONTEND_URL` with the deployed frontend URL;
- `REACT_APP_API_URL` with the deployed API URL; and
- optional `DEMO_EMAIL` and `DEMO_PASSWORD` values.

SQLite persistence requires a paid Render web-service plan. For horizontal scaling, migrate the database to PostgreSQL and run the API without a local persistent disk.

## 🗺 Roadmap

- [ ] Connect an approved transactional email provider
- [ ] Add authentication and DAO integration tests
- [ ] Add rate limiting for login and password-reset routes
- [ ] Move session storage to secure HttpOnly cookies
- [ ] Migrate from SQLite to PostgreSQL for multi-instance deployment
- [ ] Add trend charts across multiple weekly reviews

## 👩‍💻 Author

Built by **[Shreya G Amin](https://github.com/SHREYA-G-AMIN)**.

If you found WeekPulse useful, consider giving the repository a ⭐.
