# Ticket & User Management System

A minimal, object-oriented Java application designed to handle user profiles and track support tickets based on their severity. 

---

## 🚀 Features

*   **User Management:** Create and manage unique user profiles with ID, name, and email.
*   **Ticket Tracking:** Link support tickets directly to specific users.
*   **Severity Classification:** Categorize issues (e.g., *Severe*, *Mild*) to prioritize resolution.
*   **Structured Output:** Built-in display utility to print detailed ticket and reporter logs.

---

## 🛠️ Project Structure

The core logic resides under the `com.day2.proj2phase1` package:
*   `App.java` - The main entry point demonstrating system execution.
*   `User.java` - Data model representing system users.
*   `Ticket.java` - Data model representing support issues.

---

## 💻 Usage Example

The application instantiates users and links them to tickets like this:

```java
User user1 = new User(1, "Adam", "adam@gmail.com");
Ticket ticket1 = new Ticket(1, "Issue with payment system", "There is an issue with the payment system for users in Australia.", "Severe", user1);

// Outputs formatted ticket and user details to the console
ticket1.displayDetails();
