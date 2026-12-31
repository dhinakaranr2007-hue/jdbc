# Codomax Module 04 – Java Database & JDBC

A console-based Student Management System built with Java, MySQL, JDBC and Maven.

## Features
- MySQL database connection through JDBC
- Create, read, update and delete student records
- Search by student ID
- PreparedStatement for parameterized SQL
- Transaction example using `setAutoCommit(false)`, `commit()` and `rollback()`
- Input validation and try-with-resources for closing JDBC resources

## Requirements
- JDK 17 or later
- Maven 3.8+
- MySQL Server 8.0+
- MySQL Workbench (optional)

## 1. Create the database
Open MySQL Workbench or the MySQL command line and run the complete script:

`database/schema.sql`

It creates the `codomax_student_db` database and `students` table.

## 2. Configure database credentials

The application reads these environment variables:

- `MYSQL_URL` (optional; defaults to `jdbc:mysql://localhost:3306/codomax_student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
- `MYSQL_USER` (optional; defaults to `root`)
- `MYSQL_PASSWORD` (optional; defaults to an empty password)

Windows Command Prompt example (replace with your actual MySQL password):

```bat
set MYSQL_USER=root
set MYSQL_PASSWORD=your_mysql_password
```

Keep your real password private. Do not commit it to GitHub.

## 3. Run the application

Open Command Prompt in the project folder:

```bat
mvn clean compile
mvn exec:java
```

## Menu
1. Add student
2. View all students
3. Search student by ID
4. Update student
5. Delete student
6. Insert two demo students using a transaction
0. Exit

## JDBC flow

`Java CLI -> StudentRepository -> JDBC Driver -> MySQL Database`

The repository uses `Connection`, `PreparedStatement` and `ResultSet`. The transaction demo disables auto-commit, executes a batch, commits if successful, and rolls back if an SQL error occurs.

## Project structure

```text
Codomax_Module_04_Student_Management_System/
├── database/
│   └── schema.sql
├── src/main/java/com/codomax/studentapp/
│   ├── Database.java
│   ├── Main.java
│   ├── Student.java
│   └── StudentRepository.java
├── .gitignore
├── pom.xml
└── README.md
```

## Troubleshooting
- `Communications link failure`: ensure the MySQL Server service is running and port 3306 is correct.
- `Access denied for user`: verify `MYSQL_USER` and `MYSQL_PASSWORD`.
- `Unknown database`: run `database/schema.sql` first.
- `Duplicate entry`: email must be unique.
- `mvn is not recognized`: install Maven and add its `bin` folder to PATH.
