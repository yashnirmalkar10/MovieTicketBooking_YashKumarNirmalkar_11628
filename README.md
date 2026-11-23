# 🎬 Movie Ticket Booking System (Java Console App)

A clean, console-based Java application that models a cinema ticket reservation workflow using core **Object-Oriented Programming (OOP)** principles. Built as an educational prototype, it separates domain models, booking logic, and console I/O into modular classes.

---

## ✨ Features

- **Show Catalog Display:** Lists available movies, showtimes, ticket pricing, and real-time remaining seats.
- **Seat Availability Validation:** Prevents overbooking and handles invalid movie selections or non-numeric inputs gracefully.
- **Automated Price Calculation:** Dynamically computes total ticket costs based on show pricing and ticket quantity.
- **Formatted Booking Receipts:** Generates unique booking IDs (`BK1001`, `BK1002`, etc.) and prints a structured reservation summary.
- **Input Loop:** Allows users to make multiple consecutive reservations in a single session until exiting.

---

## 🏗️ OOP Design & Architecture

The application is structured around four focused classes to maintain separation of concerns:

| Class | Responsibility | OOP Concepts Applied |
| :--- | :--- | :--- |
| **`Movie`** | Stores movie ID, title, showtime, ticket price, and remaining seat count. | **Encapsulation** (`private` fields, controlled seat mutation), **Constructors** |
| **`Booking`** | Represents a confirmed reservation with auto-generated booking ID and total cost. | **Encapsulation**, immutable booking records, **Constructor-driven calculation** |
| **`BookingService`** | Manages the movie catalog, validates seat availability, and processes reservations. | **Abstraction & Modularity**, separation of business logic from UI |
| **`MovieTicketBookingApp`** | Entry point handling console menus, `Scanner` input validation, and output formatting. | **Single Responsibility Principle** (Presentation layer) |

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 17** or higher (uses Java Text Blocks `"""` and `List.copyOf`).

### Compile and Run

1. Save the source code as `MovieTicketBookingApp.java`.
2. Open a terminal in the project directory and compile the program:
   bash
   javac MovieTicketBookingApp.java
