# WeekPulse

WeekPulse is a focused weekly study planner that helps students turn broad goals into realistic subject allocations and finishable tasks. It tracks completed hours and study streaks so progress stays visible without making planning complicated.

## Features

- Secure signup and login with BCrypt password hashing and expiring server sessions
- Weekly capacity planning with automatic daily-hour guidance
- Subject-level hour allocation and progress tracking
- Small, actionable task management
- A dedicated Today view with dated focus tasks
- Weekly review metrics and reflection notes
- Editing for plans, subjects and tasks
- Secure, expiring, single-use password reset links
- Current and longest study streaks
- Responsive, accessible interface with clear loading, empty and error states
- Cascade deletion for plans, subjects and tasks
- Environment-based frontend, backend and database configuration

## Tech stack

- Frontend: React 19, React Router, Axios, CSS
- Backend: Java 17, Javalin 5, JDBC
- Database: SQLite
- Security: BCrypt
- Packaging: Maven Shade, Docker

## Run locally

### Backend

```bash
cd Backend
mvn clean package
java -jar target/weekpulse.jar
```

The API runs at `http://localhost:7070`.

### Frontend

```bash
cd frontend
cp .env.example .env
npm install
npm start
```

The web app runs at `http://localhost:3000`.

## Production configuration

Backend environment variables:

| Variable | Purpose | Default |
| --- | --- | --- |
| `PORT` | API port | `7070` |
| `FRONTEND_URL` | Allowed CORS origin | `http://localhost:3000` |
| `DATABASE_PATH` | Persistent SQLite file path | `weekpulse.db` |
| `DEMO_NAME` | Optional demo account display name | `WeekPulse Demo` |
| `DEMO_EMAIL` | Optional demo account email | unset |
| `DEMO_PASSWORD` | Optional demo password (minimum 8 characters) | unset |

Frontend environment variable:

| Variable | Purpose |
| --- | --- |
| `REACT_APP_API_URL` | Public URL of the deployed backend |

## Deploy on Render

The included `render.yaml` creates a Docker API with a persistent 1 GB disk and a React static site. In Render, choose **New → Blueprint**, connect this repository, and provide:

- `FRONTEND_URL`: the static site's final `https://...onrender.com` URL
- `REACT_APP_API_URL`: the API's final `https://...onrender.com` URL
- `DEMO_EMAIL` and `DEMO_PASSWORD`: optional credentials for an idempotent sample account

The demo account is created only when both credentials are configured and the email does not already exist. It includes a current plan, three subjects, dated tasks and partial progress. Remove the demo environment variables when you no longer need public portfolio access.

The password-reset flow prints its secure reset URL to backend logs. Connect `ResetLinkService` to an explicitly approved transactional email provider before a public production launch.

SQLite persistence requires a paid Render web-service plan because free service files are ephemeral. The Blueprint therefore uses `starter`; switch databases before scaling the API horizontally.

## API overview

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `POST` | `/user/signup` | Create an account |
| `POST` | `/user/login` | Sign in |
| `POST` | `/user/forgot-password` | Request a password reset |
| `POST` | `/user/reset-password` | Set a new password with a reset token |
| `GET/POST/PUT/DELETE` | `/weekly-plan` | Read, create, edit or delete plans |
| `GET/POST/PUT/DELETE` | `/subjects` | Manage subjects |
| `GET/POST/PUT/DELETE` | `/subtopics` | Manage tasks |
| `GET` | `/today` | Read dated focus tasks |
| `GET/PUT` | `/weekly-review/{planId}` | Read metrics and save reflection |
| `GET` | `/streak/{userId}` | Read streak statistics |

## Before a larger production launch

- Move from SQLite to PostgreSQL for multi-instance scaling
- Connect an approved transactional email provider to `ResetLinkService`
- Add rate limiting for authentication and password-reset endpoints

## Author

Built by [Shreya G Amin](https://github.com/SHREYA-G-AMIN).
