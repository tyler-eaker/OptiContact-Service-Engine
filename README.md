# OptiContact Service Engine

A robust, high-performance Java service layer designed for managing contact entities with mathematical efficiency and architectural rigor. This project demonstrates a transition from basic CRUD functionality to an optimized, scalable service engine through advanced data structure utilization and decoupled configuration management.

## 🚀 Architectural Highlights

### 1. Algorithmic Optimization
The core engine has been refactored to prioritize performance at scale. By implementing a **dual-storage architecture**, the service ensures both order persistence and search efficiency:
* **$O(1)$ Search Performance:** Utilizes a `HashMap` index for near-instantaneous contact retrieval by ID, replacing traditional $O(n)$ linear search patterns.
* **Insertion-Order Preservation:** Maintains an `ArrayList` to preserve the sequence of data entry for consistent reporting and testing requirements.

### 2. Scalable Configuration Management
To eliminate "magic numbers" and hard-coded constraints, I implemented a dynamic configuration system via the `ContactConfig` class.
* **Dynamic Overrides:** Field lengths for IDs, phone numbers, and names are initialized dynamically from an optional `contact.properties` file.
* **Static Initialization:** Uses a static block to ensure thread-safe, one-time loading of constraints with robust fallback to sensible defaults if configuration files are missing.

### 3. Rigorous Data Integrity & Validation
Data quality is enforced at the domain level within the `Contact` entity to ensure system-wide consistency:
* **Regex-Validated Inputs:** Phone numbers are strictly validated using regular expressions to ensure they contain exactly 10 digits.
* **Unique ID Generation:** Implements a collision-resistant ID generation strategy using truncated UUIDs.
* **Custom Exception Handling:** Utilizes a dedicated `ContactNotFoundException` to force consuming layers to handle missing data states explicitly, improving system reliability.

## 🛠️ Technology Stack
* **Language:** Java 11+
* **Testing:** JUnit 5 (Comprehensive suite including edge-case and negative testing)
* **Design Patterns:** Service Pattern, Data Transfer Object (DTO), and Centralized Configuration

## 🧪 Quality Assurance
The project maintains high code coverage through a rigorous unit testing suite (`ContactServiceTest` and `ContactTest`). These tests verify:
* **Boundary Conditions:** Strict enforcement of maximum length constraints for all contact fields.
* **Uniqueness Testing:** A batch test verifies the generation of 100+ unique, non-colliding IDs.
* **Exception Flow:** Confirmation that invalid inputs (nulls, incorrect lengths, non-numeric strings) trigger appropriate `IllegalArgumentException` responses.

## 📂 Project Structure
* `Contact.java`: The core domain model with internal validation logic.
* `ContactService.java`: The service layer managing high-efficiency CRUD operations.
* `ContactConfig.java`: Centralized configuration management for field constraints.
* `ContactNotFoundException.java`: Custom checked exception for robust error handling.