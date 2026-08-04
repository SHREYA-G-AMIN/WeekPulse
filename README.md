# WeekPulse

WeekPulse is a focused weekly study planner that helps students turn broad goals into realistic subject allocations and finishable tasks. It tracks completed hours and study streaks so progress stays visible without making planning complicated.

## Features

- Secure signup and login with BCrypt password hashing and expiring server sessions
- Weekly capacity planning with automatic daily-hour guidance
- Subject-level hour allocation and progress tracking
- Small, actionable task management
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

Frontend environment variable:

| Variable | Purpose |
| --- | --- |
| `REACT_APP_API_URL` | Public URL of the deployed backend |

For production, deploy the backend from `Backend/Dockerfile` with a persistent disk for the SQLite database, then deploy `frontend/build` as a static site.

## API overview

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `POST` | `/user/signup` | Create an account |
| `POST` | `/user/login` | Sign in |
| `GET/POST/DELETE` | `/weekly-plan` | Read, create or delete plans |
| `GET/POST/PUT/DELETE` | `/subjects` | Manage subjects |
| `GET/POST/PUT/DELETE` | `/subtopics` | Manage tasks |
| `GET` | `/streak/{userId}` | Read streak statistics |

## Roadmap

- Weekly reflection notes and trend charts
- PostgreSQL support for horizontal scaling

## Author

Built by [Shreya G Amin](https://github.com/SHREYA-G-AMIN).
