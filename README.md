# Secure File System Proxy

A terminal-based Java application that demonstrates the **Proxy Design Pattern**. This project simulates a simple file system where operations (Read, Write, Delete, List) are protected by a proxy layer that enforces Role-Based Access Control (RBAC).

## 📌 Project Overview

In a standard application, embedding security checks directly into the core logic can lead to messy, tightly-coupled code. This project solves that by using a **Protection Proxy**. 

The `FileSystemProxy` acts as a middleman. It intercepts all user requests, verifies their role permissions, and either forwards the request to the `RealFileSystem` or blocks it, logging the result.

### Design Patterns Used:
* **Proxy Pattern (Structural):** Secures the underlying file system without altering its core logic.
* **Singleton Pattern (Creational):** Ensures only one instance of the `AuditLog` exists to centrally record all access attempts.

## ✨ Features
* **Role-Based Access Control:** Three distinct user roles with varying permissions:
  * `Admin`: Full access (Read, Write, Delete, List).
  * `Editor`: Partial access (Read, Write, List).
  * `Viewer`: Read-only access (Read, List).
* **Audit Logging:** Every granted and denied action is timestamped and logged.
* **Separation of Concerns:** Core file logic and security logic are completely isolated from each other.

## 🛠️ Getting Started

### Prerequisites
* Java Development Kit (JDK) 8 or higher.

### Compilation and Execution (Linux / macOS / Windows)
1. Open your terminal and navigate to the project directory.
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the main application:
   ```bash
   java Main
   ```

## 💻 Example Output
<img width="1095" height="693" alt="Screenshot From 2026-04-16 22-46-28" src="https://github.com/user-attachments/assets/5f9b0720-bdad-42bd-9d72-cfd890a23565" />


## 🗂️ Project Structure
* `IFileSystem.java` - The common interface for the proxy and real subject.
* `RealFileSystem.java` - The actual system performing the work.
* `FileSystemProxy.java` - The protection proxy enforcing rules.
* `User.java` & Roles - Defines the user hierarchy and permission sets.
* `AuditLog.java` - Singleton logger for tracking access attempts.
* `Main.java` - The entry point that runs the demonstration scenarios.
