# Employee Management System

A console-based Employee Management System developed using Core Java, JDBC and MySQL. This project performs basic employee record management operations with database connectivity.

## Technologies Used

- Java
- JDBC
- MySQL
- Eclipse IDE
- Git and GitHub

## Features

- Add new employees
- View all employees
- Search employees by ID
- Update employee details
- Delete employee records
- Input validation
- Duplicate employee ID handling
- Exception handling
- Database resource management using try-with-resources

## Project Architecture

The project follows a simple DAO-Service architecture.

```text
EmployeeManagementSystem
│
└── src
    └── com.employee
        ├── Employee.java
        ├── DBConnection.java
        ├── EmployeeDAO.java
        ├── EmployeeService.java
        └── Test.java
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);
```

## Database Connection

The application connects to MySQL using JDBC.

Configure the following environment variable before running the application:

```text
DB_PASSWORD=your_mysql_password
```

The password is read securely using `System.getenv("DB_PASSWORD")` instead of being hardcoded in the source code.

Update the database URL and username in `DBConnection.java` if your local MySQL configuration is different.

## How to Run

1. Clone this repository.
2. Import the project into Eclipse as an existing Java project.
3. Add the MySQL Connector/J library to the project.
4. Create the `employee_db` database and `employees` table.
5. Configure the `DB_PASSWORD` environment variable in your run configuration.
6. Run `Test.java`.

## Learning Outcomes

- Understanding Core Java and OOP concepts.
- Connecting Java applications with MySQL using JDBC.
- Performing CRUD operations using PreparedStatement.
- Implementing DAO-Service architecture.
- Handling SQL exceptions and validating user input.
- Managing database resources using try-with-resources.

## Author

**Sangiraju Somesh Varma**

Java Backend Developer

GitHub: https://github.com/someshvarma015
