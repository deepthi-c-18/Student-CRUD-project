# 🎓 Student CRUD Project

> A simple Spring Boot student management app with Thymeleaf views, MySQL storage, and a clean CRUD workflow.

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.0.0-brightgreen" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Java-17-orange" alt="Java" />
  <img src="https://img.shields.io/badge/Thymeleaf-Template-blue" alt="Thymeleaf" />
  <img src="https://img.shields.io/badge/MySQL-Database-red" alt="MySQL" />
</p>

---

## 🚀 Project Overview

This project is a responsive CRUD application for managing student records. It uses:

- `Spring Boot` for backend APIs and app lifecycle
- `Spring Data JPA` for database operations
- `Thymeleaf` for HTML templates and server-side rendering
- `MySQL` as the persistent datastore

The app supports:

- Add new students
- View all students
- Edit student details
- Delete student records

---

## 🎯 Key Features

- ✅ Create, Read, Update, Delete student entries
- ✅ Clean Thymeleaf views for user interaction
- ✅ Flash messages for success feedback
- ✅ Auto database schema creation with `spring.jpa.hibernate.ddl-auto=update`
- ✅ Simple route-based flow: `/main`, `/add`, `/manage`, `/edit`, `/delete`

---

## 🧩 Project Structure

```text
src/
  main/
    java/
      com/spring_crud/
        DemoApplication.java
        controller/StudentController.java
        entity/Student.java
        repository/StudentRepo.java
    resources/
      templates/
        add.html
        edit.html
        main.html
        view.html
      application.properties
```

---

## 💻 How to Run

1. Make sure MySQL is running and accessible.
2. Update the database credentials in `src/main/resources/application.properties` if needed.
3. From the project root, run:

```bash
./mvnw spring-boot:run
```

4. Open your browser and visit:

```text
http://localhost:80/main
```

---

## 🛠️ Database Configuration

Default configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Tip: Change the `username` and `password` values to match your local MySQL setup.

---

## 📄 Important Files

- `DemoApplication.java` — Spring Boot app entry point
- `StudentController.java` — handles web requests and student CRUD operations
- `Student.java` — JPA entity for student data
- `StudentRepo.java` — repository interface for database access
- `templates/*.html` — Thymeleaf pages for UI

---

## ✨ Notes

- The app currently uses port `80`. If that port is already in use, change `server.port` in `application.properties`.
- The HTML templates use server-side values and simple form-based navigation.

---

## 💡 Improvements You Can Add

- Form validation and error handling
- Responsive CSS styling for mobile screens
- Pagination for the student list
- Search and filtering by student name or address

---

## 💬 Contact

If you want, I can also help you turn this project into a polished portfolio showcase with a nicer UI and mobile-friendly design.
