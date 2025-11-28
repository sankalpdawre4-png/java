# Library Management System (LMS)

A comprehensive Java-based Library Management System designed to automate and streamline library operations including book cataloging, member management, borrowing and returning books, fine calculations, and comprehensive reporting.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [How to Run](#how-to-run)
- [Usage Guide](#usage-guide)
- [Testing](#testing)
- [Contributing](#contributing)
- [Author](#author)
- [License](#license)

---

## 🎯 Overview

The Library Management System is a robust Java application that addresses modern library operational challenges by providing:

- **Automated Operations**: Digitized book management, member registration, and transaction processing
- **Efficient Searching**: Real-time search by ISBN, title, author, or category
- **Financial Management**: Automatic fine calculation for overdue books
- **Comprehensive Reporting**: Detailed analytics and member reports
- **Data Persistence**: Serialization-based secure data storage

**Institution**: VIT Bhopal University  
**Subject**: Core Java Programming  
**Student**: Sankalp Dawre (24MIM10201)  
**Academic Year**: 2024-2025

---

## ✨ Features

### Book Management Module
- ✅ Add new books with ISBN, title, author, category, and quantity
- ✅ Update book information and pricing
- ✅ Delete books from catalog with validation
- ✅ Search books by ISBN, title, author, or category
- ✅ View complete book inventory with availability status
- ✅ Track individual book copy status

### Member Management Module
- ✅ Register new members with membership type (Student/Faculty/External)
- ✅ Update member profile and contact information
- ✅ Automatic member ID generation
- ✅ Search and filter members
- ✅ Manage borrowing limits based on membership type
- ✅ View member details and borrowing history

### Transaction Management Module
- ✅ Issue books to members with automatic date tracking
- ✅ Process book returns and update availability
- ✅ Track complete borrowing history per member
- ✅ Automatic fine calculation for overdue books
- ✅ View outstanding fines and payment status
- ✅ Generate transaction reports

### Reporting & Analytics Module
- ✅ Generate member reports with statistics
- ✅ Book availability reports
- ✅ Overdue books and member fine reports
- ✅ Most borrowed books analysis
- ✅ Financial reports (fines collected, inventory value)
- ✅ Formatted table-based report display

---

## 🛠️ Technologies Used

| Component | Technology |
|-----------|-----------|
| **Programming Language** | Java 8+ |
| **IDE** | IntelliJ IDEA / Eclipse / VS Code |
| **Build Tool** | Maven / Gradle |
| **Version Control** | Git & GitHub |
| **Testing** | JUnit 5 |
| **Persistence** | Java Serialization |
| **Logging** | Java Logger |

---

## 📁 Project Structure

```
LibraryManagementSystem/
├── src/
│   └── com/library/
│       ├── models/
│       │   ├── Book.java
│       │   ├── BookCopy.java
│       │   ├── Member.java
│       │   ├── Transaction.java
│       │   └── Fine.java
│       ├── services/
│       │   ├── BookService.java
│       │   ├── MemberService.java
│       │   └── TransactionService.java
│       ├── exceptions/
│       │   ├── LibraryException.java
│       │   ├── BookNotFoundException.java
│       │   └── MemberNotFoundException.java
│       ├── ui/
│       │   ├── Menu.java
│       │   └── DisplayManager.java
│       ├── persistence/
│       │   └── FileManager.java
│       └── main/
│           └── LibraryApplication.java
├── test/
├── resources/
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🚀 Installation & Setup

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher
- **Git** for version control
- **Maven** (optional)

### Step 1: Clone the Repository
```bash
git clone https://github.com/yourusername/LibraryManagementSystem.git
cd LibraryManagementSystem
```

### Step 2: Compile the Project
```bash
javac -d out -sourcepath src src/com/library/**/*.java
```

### Step 3: Run the Application
```bash
java -cp out com.library.main.LibraryApplication
```

---

## 🎮 How to Run

### From Command Line
```bash
java -cp out com.library.main.LibraryApplication
```

### From IDE
1. Open project in IntelliJ IDEA or Eclipse
2. Navigate to `LibraryApplication.java`
3. Right-click and select "Run"

---

## 📖 Usage Guide

### Main Menu Options

```
1. Book Management
2. Member Management
3. Transaction Management
4. Reports & Analytics
5. Settings & Maintenance
6. Exit System
```

### Example: Adding a Book
```
Choice: 1 → Add New Book
Enter ISBN: 978-81-7993-010-0
Enter Title: Clean Code
Enter Author: Robert C. Martin
Enter Category: Programming
Enter Quantity: 5
Enter Price: 599.00
✓ Book added successfully!
```

### Example: Registering a Member
```
Choice: 2 → Register New Member
Enter Name: Rahul Kumar
Enter Email: rahul@example.com
Enter Phone: 9876543210
Membership Type: 1 (Student)
✓ Member registered! ID: MEM1001
```

### Example: Issuing a Book
```
Choice: 3 → Issue Book
Enter Member ID: MEM1001
Enter Book ISBN: 978-81-7993-010-0
✓ Book issued! Due Date: 2024-12-11
```

---

## ✅ Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
- BookServiceTest: 90%
- MemberServiceTest: 88%
- TransactionServiceTest: 92%
- FileManagerTest: 85%

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

---

## 📞 Support

**Student**: Sankalp Dawre  
**Registration**: 24MIM10201  
**University**: VIT Bhopal University

---

## 📜 License

MIT License - See LICENSE file for details

---

*Last Updated: November 27, 2024*
