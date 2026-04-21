# UrbanGlide Ride-Sharing System 🚗💨

UrbanGlide is a modern, full-stack ride-sharing application built as an **Object-Oriented Analysis and Design (OOAD)** project. It demonstrates the implementation of professional design patterns, architectural principles (SOLID, GRASP), and a premium user experience.

## 🏗️ Architecture & Design Patterns

This project strictly adheres to professional software engineering patterns:

### 1. Creational Patterns
*   **Factory Pattern (`RideFactory`)**: Centralizes the creation logic for Ride objects to ensure consistent initialization.
*   **Builder Pattern (`Ride.Builder`)**: Used within entities and DTOs to construct complex objects cleanly.

### 2. Structural Patterns
*   **Facade Pattern (`RideManager`)**: Provides a unified interface to the complex ride subsystem, simplifying client (Controller) interaction.
*   **Adapter Pattern (`PaymentAdapter`)**: Decouples the system from third-party payment gateways (Stripe), making it easy to swap providers.

### 3. OOAD Principles (SOLID & GRASP)
*   **Single Responsibility (SRP)**: Each class (Service, Controller, Repository) has one clearly defined job.
*   **Liskov Substitution**: The `User` and `Driver` entities correctly extend the base `Account` class.
*   **Controller (GRASP)**: Dedicated REST controllers handle system events and delegate logic to services.
*   **Information Expert (GRASP)**: Logic is placed in the classes that have the data (e.g., `Ride` handles its own state transitions).

---

## 🛠️ Tech Stack

- **Frontend**: React.js (Vite), Vanilla CSS (Glassmorphism UI), Axios, Lucide Icons.
- **Backend**: Java 17, Spring Boot 3.2, Spring Data JPA, H2 In-Memory Database.
- **Tools**: Maven, npm.

---

## 🚀 How to Execute the Project

### Prerequisites
- JDK 17 or higher
- Node.js (v18+)
- Maven

### Step 1: Run the Backend
1. Open a terminal in the `backend` folder.
2. Run the following commands:
   ```bash
   mvn clean install
   mvn spring-boot:run
