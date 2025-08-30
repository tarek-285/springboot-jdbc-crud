# Spring Boot JDBC CRUD Project

This is a simple **Spring Boot** project demonstrating **CRUD operations** using **JDBC**.  
It allows you to manage users with basic functionalities:

- Create Account
- Update User Name
- Update User City
- Delete User
- Find User by Email
- View All Users

---

## Features

- Built with **Spring Boot** and **Spring JDBC**
- Console-based menu for user interaction
- MySQL (or any JDBC-supported database) integration
- Demonstrates basic **CRUD operations** in a clean structure
- Uses `RowMapper` to map database rows to Java objects

---

## Project Structure

src/
└─ main/
├─ java/
│ └─ com/tarek/main/
│ ├─ Dao/ # Data Access Object
│ ├─ Service/ # Business Logic
│ ├─ Functionality/ # Console menu handling
│ ├─ entity/ # User entity & RowMapper
│ └─ SpringBootJdbcApplication.java
└─ resources/
└─ application.properties # Database configuration

---

## Requirements

- Java 21+
- Spring Boot 3+
- Maven
- MySQL (or any JDBC-supported database)

---

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/yourusername/springboot-jdbc-crud.git
cd springboot-jdbc-crud

2. Update application.properties with your database credentials.

3. Build and run the project:

mvn clean install
mvn spring-boot:run


4. Follow the console menu to perform CRUD operations.

Author

Tarek Hossian

License

This project is open-source and free to use.