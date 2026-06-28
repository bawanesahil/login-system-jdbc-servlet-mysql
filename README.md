# Login System using JDBC, Servlets & JSP

## Overview

This project is a basic Java Web Application developed to understand the core concepts of **JDBC**, **Jakarta Servlets**, and **JSP**. It demonstrates how Java interacts with a MySQL database, processes HTTP requests, and performs basic CRUD operations.

The project was created purely for learning purposes as I begin my Java Backend Development journey before moving on to **Hibernate** and **Spring Boot**.

---

## Features

- User Registration
- User Login Authentication
- Delete Account
- Forgot Password
- Submit Name using JSP
- Welcome, Success, Error and About Pages
- MySQL Database Connectivity using JDBC
- HTML & CSS User Interface

---

## Technologies Used

- Java
- JDBC
- Jakarta Servlet API
- JSP
- HTML5
- CSS3
- MySQL
- Apache Tomcat 10
- Eclipse IDE

---

## Project Structure

```
src
└── main
    ├── java
    │   ├── Login.java
    │   ├── Register.java
    │   ├── Deleteaccount.java
    │   ├── Forgot.java
    │   └── Submitname.java
    │
    └── webapp
        ├── index.html
        ├── register.html
        ├── delete-account.html
        ├── delete.html
        ├── forgot-password.html
        ├── about.html
        ├── success.html
        ├── welcome.html
        ├── error.html
        ├── incorrect.html
        ├── update.html
        ├── submitname.jsp
        └── WEB-INF
            └── lib
                └── mysql-connector-j.jar
```

---

## Learning Objectives

This project helped me understand:

- Connecting Java applications to MySQL using JDBC
- Loading the MySQL JDBC Driver
- Executing SQL queries using PreparedStatement
- Handling HTTP requests using Servlets
- Difference between `doGet()` and `doPost()`
- Request forwarding using RequestDispatcher
- Redirecting users with `sendRedirect()`
- Basic JSP concepts
- Deploying Java Web Applications on Apache Tomcat

---

## Database

The application uses **MySQL**.

The database contains tables for storing user information and other project data.

> **Note:**  
> The SQL database script is not included yet. I plan to add a `database.sql` file in a future update so anyone can recreate the database easily.

---

## How to Run

1. Install JDK 17 or above.
2. Install Apache Tomcat 10.
3. Import the project into Eclipse as a Dynamic Web Project.
4. Add the MySQL Connector JAR to:
   - `WEB-INF/lib`
   - Java Build Path
5. Create the required MySQL database and tables.
6. Update the database username and password inside the servlet classes.
7. Run the project on Apache Tomcat.

---

## Future Improvements

- Add complete SQL database script
- Store database credentials in a configuration file
- Add server-side input validation
- Use Sessions for authentication
- Encrypt passwords before storing them
- Improve the user interface
- Convert the project to Maven
- Rebuild the project using Hibernate
- Rebuild the project using Spring Boot

---

## Note

This project was built for educational purposes to strengthen my understanding of Java backend development fundamentals.

---

## Author

**Sahil Bawane**

GitHub: https://github.com/bawanesahil