<div align="center">

# WeekPulse

### Plan the week. Focus today. Review your progress.

A full-stack study planner that helps students turn weekly goals into focused tasks, track progress, and build consistent study habits.

[![CI](https://github.com/SHREYA-G-AMIN/WeekPulse/actions/workflows/ci.yml/badge.svg)](https://github.com/SHREYA-G-AMIN/WeekPulse/actions/workflows/ci.yml)
![React](https://img.shields.io/badge/React-19-61DAFB?logo=react&logoColor=0B1723)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Javalin](https://img.shields.io/badge/Javalin-5-5C2D91)
![SQLite](https://img.shields.io/badge/SQLite-3-003B57?logo=sqlite&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

[About](#about) · [Features](#features) · [Tech Stack](#tech-stack) · [How It Works](#how-it-works) · [Run Locally](#run-locally)

</div>

---

## About

WeekPulse is a weekly study-planning application built to make large study goals easier to manage.

Instead of keeping one long to-do list, students can create a weekly study plan, divide their available time between subjects, break each subject into smaller dated tasks, and track their progress as the week moves forward.

WeekPulse is centered around three simple questions:

- **What can I realistically complete this week?**
- **What should I focus on today?**
- **How much progress did I actually make?**

At the end of the week, students can review their completed hours and tasks and write a short reflection about what worked and what they want to improve.

## Features

- **Weekly planning** - Create a weekly plan with a date range and total study-hour goal.
- **Subject planning** - Divide available study time between different subjects.
- **Task management** - Create, edit, complete, and delete tasks with estimated hours and due dates.
- **Today's Focus** - See only the tasks scheduled for a selected day.
- **Progress tracking** - Track completed hours, tasks, and overall weekly progress.
- **Study streaks** - View current and longest study streaks.
- **Weekly review** - Compare planned and completed work and save a reflection for the week.
- **Plan editing** - Update weekly plans, subjects, and tasks whenever priorities change.
- **Responsive interface** - Works across desktop and smaller screens with purposeful animations and reduced-motion support.

## Tech Stack

**Frontend**

- React 19
- React Router
- Axios
- CSS

**Backend**

- Java 17
- Javalin 5
- JDBC
- Maven

**Database**

- SQLite

**Security**

- BCrypt password hashing
- Expiring server-side sessions
- SHA-256 password-reset token storage

## How It Works

```mermaid
flowchart LR
    A[Create account] --> B[Create weekly plan]
    B --> C[Add subjects]
    C --> D[Create dated tasks]
    D --> E[Focus on today]
    E --> F[Track progress]
    F --> G[Review the week]
```

1. Create an account and sign in.
2. Choose the week and set the total number of hours available for studying.
3. Add subjects and allocate study hours to them.
4. Break subjects into smaller tasks and give each task a due date.
5. Use **Today's Focus** to see what needs attention now.
6. Complete tasks and watch weekly progress and study streaks update.
7. Open the **Weekly Review** to reflect on the week and plan the next one better.

## Run Locally

### Prerequisites

- Java 17 or later
- Maven 3.9 or later
- Node.js 20 or later
- npm

### 1. Clone the repository

```bash
git clone https://github.com/SHREYA-G-AMIN/WeekPulse.git
cd WeekPulse
```

### 2. Start the backend

```bash
cd Backend
mvn clean package
java -jar target/weekpulse.jar
```

The backend runs at `http://localhost:7070`.

### 3. Start the frontend

Open another terminal from the project root:

```bash
cd frontend
npm install
npm start
```

The application opens at `http://localhost:3000`.

The local frontend automatically connects to the backend at `http://localhost:7070`, so no additional configuration is required for the default local setup.

## Security Highlights

- Passwords are salted and hashed using **BCrypt** before being stored.
- Login creates an expiring server-side session instead of storing passwords in the browser.
- Protected backend routes verify the signed-in user before returning data.
- Ownership checks prevent one user from accessing another user's plans, subjects, or tasks.
- Password-reset tokens are random, expire after 30 minutes, and can only be used once.
- Only a SHA-256 hash of each reset token is stored in the database.
- Existing sessions are invalidated after a successful password reset.

---

<div align="center">

**Plan with intention. Build momentum. Make every week count.**

</div>
