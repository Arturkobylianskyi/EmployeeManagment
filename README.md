

# Employee Management System (CLI)

 A console-based application for managing employee records, built with **Java** using the **MVC (Model-View-Controller)** architectural pattern.This project demonstrates Object-Oriented Design (OOD), data validation, and persistent storage through object serialization.

## Stack
* **Java 21**
* **MVC Architecture**
* **Object Serialization** (Java Streams & `Serializable`)
* **Compression** (GZIP and ZIP support)
* **UML Design** (VOPC - View Of Participating Classes)

## Features & Roles
The system distinguishes between two specific types of employees, each with unique attributes:
* **Director (Dyrektor):** Includes professional features such as monthly cost limits, business card numbers, and salary bonuses
* **Sales Representative (Handlowiec):** Includes commission rates and monthly commission limits

### Key Functionalities:
1. **Employee Listing:** Browse all employees with pagination support.
2. **Add Employee:** Interactive input with real-time data validation.
3. **Remove Employee:** Search and delete records based on a specific PESEL identifier.
4. **Backup System:** Save and restore the entire database using serialized streams with GZIP/ZIP compression.

## Data Validation
* **PESEL Checksum:** Implementation of the formal algorithm to verify the mathematical correctness of the identification number.
* **Uniqueness:** The system ensures that every employee stored has a unique PESEL identifier.

## API / CLI Operations

| Command | Action | Description |
| :--- | :--- | :--- |
| `1` | **List** | Display employees one by one. |
| `2` | **Add** | Create a new Director or Sales Rep. |
| `3` | **Remove** | Delete an existing employee by PESEL. |
| `4` | **Backup** | Export/Import data with [Z]ip or [G]zip. |

## UML Architecture
The project is designed using core OOP principles: **Encapsulation, Inheritance, and Polymorphism**.

```mermaid
classDiagram
    class Serializable { <<interface>> }

    namespace ControllerPackage {
        class UserController {
            -Employees employees
            -View view
            +startApp()
            +addEmployee()
            +deleteEmployee()
            +backup()
        }
    }

    namespace ModelPackage {
        class Employee { <<abstract>> }
        class Director {
            -int salaryBonus
            -String cardNumber
        }
        class Handler {
            -int commissionRate
            -int monthlyCommissionLimit
        }
        class Employees {
            -List~Employee~ employeeList
            +addEmployee()
            +peselExist()
        }
        class BackupManager {
            +save()$
            +load()$
        }
    }

    Serializable <|.. Employees
    Serializable <|.. Employee
    Employee <|-- Director
    Employee <|-- Handler
    Employees "1" *-- "*" Employee
    UserController --> Employees
```

## Setup & Run
1. Clone the repository.
2. Compile the source code:
   ```bash
   javac -d bin src/**/*.java
   ```
3. Run the application:
   ```bash
   java -cp bin AppPackage.Main
   ```

