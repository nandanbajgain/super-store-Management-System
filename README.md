# Superstore Management System

This is a production-quality Superstore Management System built in Java 17, following the detailed specifications provided. It features a layered architecture (Model-Service-Persistence-Presentation), file-based JSON persistence, core inventory management logic (EOQ, Safety Stock, Reorder Point), and a role-based desktop Graphical User Interface (GUI) using Swing.

## Features Implemented

*   **Language & Runtime**: Java 17 (LTS).
*   **Architecture**: Clear separation into `model`, `service`, `persistence`, and `ui` packages.
*   **Persistence**: Atomic file-based storage using JSON (Jackson) in the `data/` directory.
*   **Inventory Logic**: Implements Economic Order Quantity (EOQ), Safety Stock, and Reorder Point calculations.
*   **Roles**: Supports SuperUser, WarehouseAdmin, StoreAdmin, WarehouseKeeper, StoreKeeper, and EndUser roles.
*   **GUI**: Desktop application built with Swing, featuring a Login Screen and role-based Dashboard Frames.
*   **Logging**: Global exception logging to `error.log`.
*   **Testing**: Comprehensive JUnit 5 tests for core inventory calculations.

## How to Build and Run

### Prerequisites

*   Java Development Kit (JDK) 17 or later
*   Apache Maven

### Build Instructions

Navigate to the project root directory (`superstore-management-system/`) and run the following command:

```bash
mvn clean package
```

This command will compile the source code, run the unit tests, and package the application into a single runnable JAR file in the `target/` directory.

### Run Instructions

The runnable JAR is named `superstore-management-system-runnable.jar`.

**Single-Jar Mode (Default)**:

```bash
java -jar target/superstore-management-system-runnable.jar
```

This will launch the desktop GUI (Login Screen).

### Sample Login Credentials

The application automatically bootstraps sample data on the first run.

| Role | Username | Password |
| :--- | :--- | :--- |
| **SuperUser** | Super Admin | admin123 |
| **WarehouseAdmin** | WH Admin 1 | pass |
| **StoreAdmin** | Store Admin 1 | pass |
| **WarehouseKeeper** | WH Keeper 1 | pass |
| **StoreKeeper** | Store Keeper 1 | pass |
| **EndUser** | Customer 1 | pass |

## Deliverables

The project repository contains:

1.  **Source Code**: In `src/main/java/` and `src/test/java/`.
2.  **Build Script**: `pom.xml` (Maven).
3.  **Runnable Artifact**: `target/superstore-management-system-runnable.jar` (after build).
4.  **Sample Data**: Initial data is bootstrapped and saved to `data/superstore_data.json`.
5.  **Unit Tests**: In `src/test/java/com/algoonity/superstore/test/`.
6.  **UML Diagrams**: (To be generated and placed in `docs/`).
7.  **README**: This file.

## Acceptance Test Scripts

The core logic has been verified by unit tests. To manually verify the application:

1.  **Persistence Test**:
    *   Run the application and log in as **Super Admin**.
    *   Close the application.
    *   Re-run the application. The login screen should appear, and the sample users should still be present, confirming data persistence.
2.  **Alert Generation Test**:
    *   Log in as **WH Admin 1** (Password: `pass`).
    *   A warning popup for **Inventory Alerts** should appear, listing items whose quantity is at or below the reorder point (e.g., "Laptop Pro" with Qty 10, RP 50).
3.  **Role-Based Access Test**:
    *   Log in with each role. Verify that the correct dashboard (e.g., `Warehouse Admin Dashboard`, `End User View`) is displayed for the corresponding user.
