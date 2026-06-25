# Online Bookstore (Java)

A Java application for an online bookstore, organized in a layered architecture
(model, DAO/database, services, controller). It uses JDBC to talk to a MySQL
database for managing books, users, memberships, and orders.

## Features

- Book catalog management
- User accounts and memberships
- Order handling
- Layered design: model → DAO → service → controller

## Tech Stack

- Java (JDBC)
- MySQL

## Project Structure

```
src/com/project/bookstore/
├── model/        # Entities: Book, User, Orders, Memberships
├── database/     # JDBC DAOs + DatabaseConnection
├── services/     # Business logic
└── controller/   # BookManager, AdminManager
```

## Setup

1. Create a MySQL database named `onlinebookstore_db`.
2. Set your database password as an environment variable (the connection reads
   it from `DB_PASSWORD`):
   ```bash
   export DB_PASSWORD=your_db_password    # Windows: set DB_PASSWORD=your_db_password
   ```
3. Open the project in your IDE (Eclipse/IntelliJ), ensure the MySQL JDBC driver
   is on the classpath, and run.

## Security

Database credentials are not hardcoded — the password is read from the
`DB_PASSWORD` environment variable.

## License

Released under the [MIT License](LICENSE).
