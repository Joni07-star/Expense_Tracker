# Expense Tracker

A Java application to record and manage personal expenses, with data stored in a MySQL database.

## Features

- Add expenses with amount, category, date and note
- View all recorded expenses
- Edit and delete expenses
- Track spending totals by category or period

> Features are being built step by step. The database connection is already working.

## Tech Stack

- **Language:** Java
- **Build tool:** Maven
- **Database:** MySQL
- **IDE:** IntelliJ IDEA

## Getting Started

### Prerequisites

- JDK 17 or later
- Maven
- MySQL Server

### Setup

1. Clone the repository
   ```bash
   git clone https://github.com/Joni07-star/ExpenseTracker.git
   cd ExpenseTracker
   ```

2. Create the database
   ```sql
   CREATE DATABASE expense_tracker;
   ```

3. Update your MySQL username and password in the database connection class.

4. Build and run
   ```bash
   mvn clean install
   mvn exec:java
   ```

## Project Structure

```
ExpenseTracker/
├── src/main/java/     # Application source code
├── pom.xml            # Maven configuration and dependencies
└── README.md
```

## Roadmap

- [x] Project setup with Maven
- [x] MySQL database connection
- [ ] Add / view / edit / delete expenses
- [ ] Category-wise summary
- [ ] Monthly reports

## Author

**Jala Joni** — [GitHub](https://github.com/Joni07-star)
