# 🎓 ADVANCED SOFTWARE ENGINEERING (SWE7302)

---

## 🔧 REFACTORING A LEGACY SYSTEM WITH DESIGN PATTERNS

### 🍽️ SMART RESTAURANT ORDER & INVENTORY SYSTEM

---

## 📋 ## 📋 PROJECT OVERVIEW

A modular restaurant management and digital ordering platform implemented in **Java** using *object-oriented design principles*, *enterprise architecture patterns*, and *modern software engineering practices*.

The system demonstrates the application of **SOLID principles**, **layered architecture**, and **multiple design patterns** to deliver a scalable and maintainable restaurant management solution.

This project refactors a legacy restaurant management system `(LegacyRestaurant.java)` into a modern, maintainable, and scalable Smart Restaurant Order & Inventory System using **Object-Oriented Principles** and **Design Patterns**.

---

## ⚠️ ORIGINAL LEGACY SYSTEM PROBLEMS

1. **Hard-coded menu and discount logic**
2. **No separation of concerns**
3. **Difficult to extend or maintain**

This project was developed as part of an **MSc Software Engineering** architectural design and implementation study.

---

## 🎯 ## 🎯 PROJECT OBJECTIVE

The Smart Restaurant System was designed to achieve the following architectural goals:

- **Maintainability** – clear modular structure and low coupling between components
- **Scalability** – architecture capable of supporting increasing numbers of users and transactions
- **Extensibility** – new features can be added without modifying existing system components
- **Separation of Concerns** – presentation, business logic, and persistence layers are strictly separated

These goals were achieved through **layered architecture**, **interface-driven development**, and **design pattern implementation**.

---

## 🏗️ DESIGN PATTERNS IMPLEMENTED

## 🏗️ DESIGN PATTERNS IMPLEMENTED

The system demonstrates the use of multiple design patterns across three pattern categories.

### 1️⃣ Creational Design Patterns

#### **Factory Pattern**

The Factory Pattern centralizes object creation and decouples the client from concrete class implementations.

**Implementation:**
- Creating different menu item types: `Meal`, `Drink`

**Benefits:**
- ✅ Supports the Open-Closed Principle
- ✅ Simplifies object instantiation
- ✅ Enables easy introduction of new menu item types

#### **Singleton Pattern**

The Singleton Pattern ensures that certain classes have only one instance throughout the application lifecycle.

**Implementation:**
- Database connection manager

**Benefits:**
- ✅ Prevents multiple database connections
- ✅ Centralizes configuration management
- ✅ Reduces resource consumption

---

### 2️⃣ Structural Design Patterns

#### **Composite Pattern**

The Composite Pattern is used to represent hierarchical menu structures.

**Benefits:**
- ✅ Treats individual items and groups uniformly
- ✅ Simplifies menu traversal and management
- ✅ Supports recursive menu structures

#### **Facade Pattern**

The Facade Pattern provides a simplified interface to complex subsystems.

**Implementation:**
- `SmartRestaurantFacade`

**Responsibilities:**
- Coordinate menu retrieval
- Process orders
- Communicate with service and DAO layers

**Benefits:**
- ✅ Reduces coupling between the UI and backend logic
- ✅ Simplifies interaction with the system

---

### 3️⃣ Behavioral Design Patterns

#### **Strategy Pattern**

The Strategy Pattern encapsulates interchangeable algorithms.

**Implementation:**
- Pricing strategies: *Standard pricing*, *Discount pricing*, *Promotional pricing*

**Benefits:**
- ✅ Runtime algorithm selection
- ✅ Improved extensibility
- ✅ Eliminates complex conditional statements

#### **Observer Pattern**

The Observer Pattern allows system components to react automatically to events.

**Implementation:**
- Order status updates notifying:
  - Kitchen display
  - Customer interface
  - Order tracking system

**Benefits:**
- ✅ Loose coupling between components
- ✅ Real-time system updates

#### **Command Pattern**

The Command Pattern encapsulates system operations as objects.

**Implementation:**
- `SubmitOrderCommand`
- `CancelOrderCommand`

**Benefits:**
- ✅ Supports request logging
- ✅ Enables command queuing
- ✅ Improves action management

---

## 💾 DAO PATTERN IMPLEMENTATION

## 💾 DAO PATTERN IMPLEMENTATION

The Data Access Object (DAO) Pattern isolates database access logic from business logic.

**Example DAO classes:**
- `MenuDAO`
- `OrderDAO`
- `CustomerDAO`

**Benefits:**
- ✅ Improves modularity
- ✅ Enhances testability
- ✅ Allows database technology replacement without affecting application logic

---

## 📸 SCREENSHOTS & DEMONSTRATIONS

This are Screenshots to show the app is running fine

### 1️⃣ Legacy Smart Restaurant Code
![alt text](image-3.png)

### 2️⃣ Main.java Running
![alt text](image-2.png)

### 3️⃣ Dashboard & Menu Page
![alt text](image.png)
![alt text](image-4.png)

### 4️⃣ Successful Test Execution
![alt text](image-1.png)

### 5️⃣ Database Screenshots
![alt text](image-5.png)

---

## ✨ Key Features

- **Modular Architecture** - Clean separation of concerns
- **Enterprise Patterns** - Multiple design patterns implemented
- **Database Integration** - Robust DAO layer
- **User Interface** - JavaFX-based GUI
- **Comprehensive Testing** - Full unit test coverage
- **Scalable Design** - Ready for extension and enhancement


