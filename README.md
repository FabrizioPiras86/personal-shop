# personal-expense-tracker

> Also available in [Italian](README.it.md)

A small personal finance tool for tracking daily expenses. Built with Spring Boot on the backend and Angular on the frontend. All data is stored in memory — no database required.

## Stack

- **Backend**: Java 17, Spring Boot 3.2, Maven
- **Frontend**: Angular 17, Bootstrap 5, Chart.js

## Features

- Add, edit, and delete expenses
- Assign expenses to categories with custom colors
- Filter expenses by year, month, and category
- Monthly totals and per-category breakdowns
- Dashboard with a summary of the current month and a bar chart

## Repository structure

```
personal-expense-tracker/
├── backend/          Spring Boot application
└── frontend/         Angular application
```

## Getting started

### Backend

Requires Java 17 and Maven.

```bash
cd backend
mvn spring-boot:run
```

The API starts on `http://localhost:8080`. Seed data is loaded automatically on startup.

### Frontend

Requires Node.js 18+ and the Angular CLI.

```bash
cd frontend
npm install
npm start
```

The app opens at `http://localhost:4200`.

## Data persistence

All data lives in memory. Restarting the backend resets everything to the initial seed data. There is no database, no file storage, and no external dependencies beyond the JVM.

## Main endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /api/categories | List all categories |
| POST | /api/categories | Create a category |
| PUT | /api/categories/{id} | Update a category |
| DELETE | /api/categories/{id} | Delete a category |
| GET | /api/expenses | List expenses (filterable) |
| POST | /api/expenses | Create an expense |
| PUT | /api/expenses/{id} | Update an expense |
| DELETE | /api/expenses/{id} | Delete an expense |
| GET | /api/expenses/summary/monthly | Monthly totals |
| GET | /api/expenses/summary/by-category | Totals by category |
| GET | /api/dashboard | Dashboard summary |

Query params for `GET /api/expenses`: `year`, `month`, `categoryId`, `startDate`, `endDate`.

## Dashboard

The dashboard shows the total spent in the current month, the number of expenses, the leading category, and an all-time total. A bar chart breaks down spending by category for the selected month.

## Possible improvements

- Persistent storage (PostgreSQL or SQLite)
- Export to CSV
- Multi-month trend chart
- Budget limits per category
- PWA support for mobile use
