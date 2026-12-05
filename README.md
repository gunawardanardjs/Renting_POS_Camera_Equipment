# GearRent Pro

GearRent Pro is a JavaFX desktop application for managing equipment rentals. It provides role-based views for administrators, branch managers, and staff.

## Features

- Sign in and open a view based on the user's role
- Manage branches, categories, equipment, and customers
- Work with reservations and rentals
- View overdue rentals and reports
- Dashboard view

## Technology

- Java 17 or later (JavaFX 22 runtime requirement)
- JavaFX 22 (Controls and FXML)
- Maven
- MySQL with MySQL Connector/J 9.5.0

The Maven compiler is configured with Java release 11. Use a JDK version compatible with JavaFX 22 to build and run the application.

## Prerequisites

1. Install a JDK 17 or later and Maven.
2. Install and start MySQL Server.
3. Create the `gearrent_pro` database and configure its schema and initial data. This repository does not include a database initialization script.
4. Configure the database URL, username, and password in `src/main/java/lk/ijse/db/DBConnection.java` for your local environment. Do not commit credentials.

## Run

From the project root, run:

```shell
mvn clean javafx:run
```

To compile without starting the JavaFX application:

```shell
mvn clean package
```

The application starts at the login screen. Sign-in requires a valid active user in the configured database.

## Administrator account

The repository does not include a database seed script. The following account names were supplied for the configured database:

| Account | Expected access |
| --- | --- |
| `admin` | Administrator |
| `manager_pnd` | Manager |
| `manager_gle` | Manager |
| `staff_pnd` | Staff |
| `staff_gle` | Staff |

Passwords are intentionally not listed here because this README is tracked in source control. Enter the password provided to you locally when signing in. If these accounts are not already present in your database, create active users with the corresponding roles; the login code expects the administrator role to be exactly `Admin`.

For local database setup, replace each `REPLACE_WITH_...` value below with your own account details before running the statement:

```sql
INSERT INTO `User`
    (username, password, full_name, email, role, branch_id, status)
VALUES
    ('REPLACE_WITH_ADMIN_USERNAME',
     'REPLACE_WITH_UNIQUE_PASSWORD',
     'REPLACE_WITH_ADMIN_NAME',
     'REPLACE_WITH_ADMIN_EMAIL',
     'Admin',
     NULL,
     'Active');
```

These are placeholders, not working credentials. Do not put real account passwords in this README or commit them to source control. **Important:** the current authentication implementation compares passwords as plain text in the database; this is not suitable for production. Use only a local development database with non-sensitive credentials until password hashing is implemented.

## Project layout

```text
src/
  main/
    java/lk/ijse/       Java application, controllers, DAOs, entities, and services
    resources/lk/ijse/  JavaFX FXML views
pom.xml                 Maven dependencies and JavaFX run configuration
```
