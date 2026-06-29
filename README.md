# Student Management System using JDBC

## Project Description

This is a Java console application developed using JDBC and MySQL.
It performs CRUD (Create, Read, Update and Delete) operations on a Student database.

## Technologies Used

- Java
- JDBC
- MySQL
- Eclipse IDE

## Features

- Add Student
- View Students
- Update Student
- Delete Student
- Menu Driven Program

## Database Table

```sql
CREATE TABLE student(
    id INT PRIMARY KEY,
    name VARCHAR(50),
    course VARCHAR(50),
    marks INT
);
```

## Project Structure

```
StudentManagementSystem
│
├── src
│   └── com.jdbc
│       ├── DBConnection.java
│       ├── Student.java
│       ├── StudentDAO.java
│       └── Main.java
```

## Author

Snega M