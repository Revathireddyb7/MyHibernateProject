# Java Hibernate Student CRUD Application

A simple console-based (CRUD) application for managing student records, built with Java and Hibernate ORM. This project demonstrates core Hibernate functionality, proactive database validation, and robust user input handling.

---

## 🚀 Technologies Used

* **Java**
* **Hibernate ORM**
* **Postgresql** 
* **Maven** 
* **JDBC**

---

## 💡 Key Features & Learning Highlights

This project was a practical exercise in building a reliable backend application.

* **Full CRUD Operations:** Implements all four Create, Read, Update, and Delete operations for student records.

* **Proactive Primary Key Validation:** This is the key feature. Instead of letting the application crash with a `ConstraintViolationException` on a duplicate ID, the app **proactively checks the database** first. If a user tries to enter an ID that already exists, they are immediately prompted to enter a new one. This ensures data integrity and a smooth user experience.

* **Robust Input Error Handling:** The application will not crash on invalid input. It uses a `try-catch` block within a `while` loop to catch Java's `InputMismatchException` (e.g., if a user types "abc" for a number). It then clears the scanner buffer and re-prompts the user for correct input.

* **Hibernate Session & Transaction Management:** Demonstrates the correct use of Hibernate's `Session` and `Transaction` to safely read from and write to the database.

---
