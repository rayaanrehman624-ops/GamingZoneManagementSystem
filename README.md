# 🎮 Gaming Zone Management System

### Smart Room Allocation | Customer Management | Data Structures & Algorithms

A Java-based console application developed for the **Data Structures Lab**. This project helps manage a gaming zone with 30 rooms and 150 seats through automatic room allocation, customer management, booking history, waiting queues, sorting, and searching.

---

## 📌 Project Overview

The Gaming Zone Management System is designed to simplify gaming room reservations and seat management.

The system automatically allocates available seats to customers according to their group size. If no seats are available, customers are added to a waiting queue until space becomes available.

This project demonstrates the practical implementation of Data Structures and Algorithms using Java.

## 🎯 Objectives

- Automate gaming room and seat allocation.
- Manage customer information and bookings.
- Maintain a waiting list for customers.
- Implement Stack and Queue operations.
- Apply sorting and searching algorithms.
- Reduce manual work and improve booking management.

## ⚙️ Project Specifications

| Feature | Details |
|---|---|
| Programming Language | Java |
| Application Type | Console-Based |
| Total Rooms | 30 |
| Seats per Room | 5 |
| Total Capacity | 150 People |
| Storage | In-Memory |
| Database | Not Required |
| IDE | VS Code / IntelliJ IDEA / Eclipse |

## ✨ Main Features

- **Room Management:** View all 30 rooms and their availability.
- **Automatic Allocation:** Allocate seats according to customer group size.
- **Customer Management:** Add and manage customer records.
- **Booking Management:** Create and maintain booking records.
- **Waiting Queue:** Manage customers waiting for available seats.
- **Undo Booking:** Undo the latest booking using Stack.
- **Booking History:** View previous successful bookings during the current session.
- **Sorting:** Sort rooms using different sorting algorithms.
- **Searching:** Search for rooms and customers.
- **Availability Tracking:** Check occupied and available seats.

## 🧠 Data Structures Used

| Data Structure | Implementation | Purpose |
|---|---|---|
| Array | Boolean Array | Stores seat availability |
| ArrayList | Java ArrayList | Stores customers and bookings |
| Queue | LinkedList | Manages waiting customers |
| Stack | ArrayList | Supports undo booking operations |

## 🔍 Algorithms Used

| Algorithm | Purpose |
|---|---|
| Bubble Sort | Sort rooms by available seats |
| Selection Sort | Sort rooms by room number |
| Insertion Sort | Sort rooms by occupied seats |
| Linear Search | Search rooms and customers |
| Binary Search | Search customers by ID |

## 🏗️ Project Structure

```text
Gaming-Zone-Management-System/
│
├── Main.java
├── Room.java
├── Customer.java
├── Booking.java
├── GamingZone.java
├── SortingAlgorithms.java
├── SearchingAlgorithms.java
├── BookingQueue.java
├── BookingStack.java
│
└── README.md
```

## 💻 Requirements

- Java Development Kit (JDK 21 recommended)
- VS Code, IntelliJ IDEA, or Eclipse
- Basic knowledge of Java

## 🚀 How to Run the Project

**Step 1: Clone the repository**

```bash
git clone https://github.com/YOUR-USERNAME/Gaming-Zone-Management-System.git
```

**Step 2: Open the project folder**

```bash
cd Gaming-Zone-Management-System
```

**Step 3: Compile the Java files**

```bash
javac *.java
```

**Step 4: Run the application**

```bash
java Main
```

## 📊 Example Scenario

Suppose 7 customers arrive together.

- Room 1 has 5 available seats.
- Room 2 has 5 available seats.
- The system allocates 5 seats in Room 1.
- The remaining 2 customers are allocated seats in Room 2.

**Result:** 7 customers are successfully accommodated using 2 rooms.

## 🔄 System Workflow

1. Start the application.
2. Display the main menu.
3. Select a required operation.
4. Enter customer details.
5. Allocate available seats automatically.
6. Store booking information.
7. Update room availability.
8. Display booking and customer records.

## ⚠️ Limitations

- The application uses in-memory storage.
- Data is not permanently saved after closing the program.
- The interface is console-based.
- Each room has a fixed capacity of five seats.

## 🔮 Future Improvements

- Add a graphical user interface (GUI).
- Integrate a database for permanent storage.
- Add online booking functionality.
- Generate booking reports.
- Add administrator login and authentication.

## 🎓 Academic Information

**Project Name:** Gaming Zone Management System  
**Course:** Data Structures Lab Monday (9:00 AM – 12:00 PM)  
**Instructor:** Miss Faiza Irfan  
**Project Type:** Open-Ended Lab (OEL)  
**Programming Language:** Java

## 👨‍💻 Developed By

**Student Project – Data Structures Lab**

## 📜 License

This project is developed for educational and academic purposes.

---

⭐ If you find this project useful, consider giving this repository a star!

**Gaming Zone Management System — Making Room Allocation Smarter!**
