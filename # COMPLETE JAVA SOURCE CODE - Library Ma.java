# COMPLETE JAVA SOURCE CODE - Library Management System

## Package: com.library.models

### Book.java

```java
package com.library.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String isbn;
    private String title;
    private String author;
    private String category;
    private double price;
    private int totalQuantity;
    private int availableQuantity;
    private List<BookCopy> copies;
    private LocalDateTime dateAdded;
    
    public Book(String isbn, String title, String author, String category, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.totalQuantity = 0;
        this.availableQuantity = 0;
        this.copies = new ArrayList<>();
        this.dateAdded = LocalDateTime.now();
    }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getTotalQuantity() { return totalQuantity; }
    public int getAvailableQuantity() { return availableQuantity; }
    public List<BookCopy> getCopies() { return copies; }
    public LocalDateTime getDateAdded() { return dateAdded; }
    
    public void addCopies(int count) {
        for (int i = 0; i < count; i++) {
            BookCopy copy = new BookCopy(this.isbn, BookCopy.Status.AVAILABLE);
            copies.add(copy);
        }
        this.totalQuantity += count;
        this.availableQuantity += count;
    }
    
    public BookCopy getAvailableCopy() {
        for (BookCopy copy : copies) {
            if (copy.getStatus() == BookCopy.Status.AVAILABLE) {
                return copy;
            }
        }
        return null;
    }
    
    public void borrowCopy(String copyId) {
        for (BookCopy copy : copies) {
            if (copy.getCopyId().equals(copyId)) {
                copy.setStatus(BookCopy.Status.BORROWED);
                this.availableQuantity--;
                break;
            }
        }
    }
    
    public void returnCopy(String copyId) {
        for (BookCopy copy : copies) {
            if (copy.getCopyId().equals(copyId)) {
                copy.setStatus(BookCopy.Status.AVAILABLE);
                this.availableQuantity++;
                break;
            }
        }
    }
    
    @Override
    public String toString() {
        return String.format("Book{ISBN='%s', Title='%s', Author='%s', Category='%s', Price=%.2f, Available=%d/%d}",
                isbn, title, author, category, price, availableQuantity, totalQuantity);
    }
}
```

### Member.java

```java
package com.library.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

public class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum MembershipType {
        STUDENT(5, "Student"),
        FACULTY(10, "Faculty"),
        EXTERNAL(3, "External");
        
        private final int borrowLimit;
        private final String displayName;
        
        MembershipType(int borrowLimit, String displayName) {
            this.borrowLimit = borrowLimit;
            this.displayName = displayName;
        }
        
        public int getBorrowLimit() { return borrowLimit; }
        public String getDisplayName() { return displayName; }
    }
    
    private static int memberCounter = 1000;
    
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private MembershipType membershipType;
    private LocalDateTime registrationDate;
    private List<String> borrowingHistory;
    private double outstandingFine;
    
    public Member(String name, String email, String phone, MembershipType type) {
        this.memberId = "MEM" + (++memberCounter);
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipType = type;
        this.registrationDate = LocalDateTime.now();
        this.borrowingHistory = new ArrayList<>();
        this.outstandingFine = 0.0;
    }
    
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public MembershipType getMembershipType() { return membershipType; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public List<String> getBorrowingHistory() { return borrowingHistory; }
    public double getOutstandingFine() { return outstandingFine; }
    
    public void setOutstandingFine(double fine) { this.outstandingFine = fine; }
    public void addFine(double fine) { this.outstandingFine += fine; }
    public void payFine(double amount) { this.outstandingFine = Math.max(0, outstandingFine - amount); }
    
    public int getBorrowLimit() { return membershipType.getBorrowLimit(); }
    public int getCurrentBorrowCount() { return borrowingHistory.size(); }
    public boolean canBorrow() { return getCurrentBorrowCount() < getBorrowLimit(); }
    
    public void addBorrowRecord(String isbn) { borrowingHistory.add(isbn); }
    public void removeBorrowRecord(String isbn) { borrowingHistory.remove(isbn); }
}
```

### Transaction.java

```java
package com.library.models;

import java.io.Serializable;
import java.time.*;
import java.util.UUID;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum TransactionType { ISSUE, RETURN }
    public enum Status { ACTIVE, COMPLETED, OVERDUE }
    
    private String transactionId;
    private String memberId;
    private String isbn;
    private String copyId;
    private TransactionType type;
    private Status status;
    private LocalDateTime issueDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    private double fineAmount;
    private boolean finePaid;
    
    public Transaction(String memberId, String isbn, String copyId) {
        this.transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8);
        this.memberId = memberId;
        this.isbn = isbn;
        this.copyId = copyId;
        this.type = TransactionType.ISSUE;
        this.status = Status.ACTIVE;
        this.issueDate = LocalDateTime.now();
        this.dueDate = issueDate.plusDays(14);
        this.returnDate = null;
        this.fineAmount = 0.0;
        this.finePaid = false;
    }
    
    public String getTransactionId() { return transactionId; }
    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public String getCopyId() { return copyId; }
    public LocalDateTime getIssueDate() { return issueDate; }
    public LocalDateTime getDueDate() { return dueDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public double getFineAmount() { return fineAmount; }
    public Status getStatus() { return status; }
    
    public void returnBook() {
        this.returnDate = LocalDateTime.now();
        this.type = TransactionType.RETURN;
        
        if (returnDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, returnDate);
            this.fineAmount = daysOverdue * 10;
            this.status = Status.OVERDUE;
        } else {
            this.status = Status.COMPLETED;
        }
    }
    
    public boolean isOverdue() {
        if (status == Status.COMPLETED || status == Status.OVERDUE) {
            return status == Status.OVERDUE;
        }
        return LocalDateTime.now().isAfter(dueDate);
    }
    
    public double getCurrentFine() {
        if (isOverdue() && returnDate == null) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, LocalDateTime.now());
            return daysOverdue * 10;
        }
        return fineAmount;
    }
}
```

## Package: com.library.services

### BookService.java

```java
package com.library.services;

import com.library.models.Book;
import com.library.exceptions.BookNotFoundException;
import java.util.*;

public class BookService {
    private Map<String, Book> bookCatalog;
    
    public BookService() {
        this.bookCatalog = new HashMap<>();
    }
    
    public void addBook(Book book) throws IllegalArgumentException {
        if (bookCatalog.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Book with ISBN '" + book.getIsbn() + "' already exists!");
        }
        bookCatalog.put(book.getIsbn(), book);
        System.out.println("✓ Book added successfully: " + book.getTitle());
    }
    
    public Book findByISBN(String isbn) throws BookNotFoundException {
        Book book = bookCatalog.get(isbn);
        if (book == null) {
            throw new BookNotFoundException(isbn);
        }
        return book;
    }
    
    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        String searchTerm = title.toLowerCase();
        for (Book book : bookCatalog.values()) {
            if (book.getTitle().toLowerCase().contains(searchTerm)) {
                results.add(book);
            }
        }
        return results;
    }
    
    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        String searchTerm = author.toLowerCase();
        for (Book book : bookCatalog.values()) {
            if (book.getAuthor().toLowerCase().contains(searchTerm)) {
                results.add(book);
            }
        }
        return results;
    }
    
    public List<Book> getByCategory(String category) {
        List<Book> results = new ArrayList<>();
        String searchTerm = category.toLowerCase();
        for (Book book : bookCatalog.values()) {
            if (book.getCategory().toLowerCase().equals(searchTerm)) {
                results.add(book);
            }
        }
        return results;
    }
    
    public Collection<Book> getAllBooks() {
        return bookCatalog.values();
    }
    
    public void updateBook(String isbn, Book updatedBook) throws BookNotFoundException {
        if (!bookCatalog.containsKey(isbn)) {
            throw new BookNotFoundException(isbn);
        }
        bookCatalog.put(isbn, updatedBook);
        System.out.println("✓ Book updated successfully");
    }
    
    public void deleteBook(String isbn) throws BookNotFoundException {
        if (!bookCatalog.containsKey(isbn)) {
            throw new BookNotFoundException(isbn);
        }
        bookCatalog.remove(isbn);
        System.out.println("✓ Book deleted successfully");
    }
    
    public int getTotalBooksCount() {
        return bookCatalog.size();
    }
}
```

### MemberService.java

```java
package com.library.services;

import com.library.models.Member;
import com.library.exceptions.MemberNotFoundException;
import java.util.*;

public class MemberService {
    private Map<String, Member> members;
    private Map<String, Member> membersByEmail;
    
    public MemberService() {
        this.members = new HashMap<>();
        this.membersByEmail = new HashMap<>();
    }
    
    public Member registerMember(String name, String email, String phone, Member.MembershipType type) {
        if (membersByEmail.containsKey(email)) {
            throw new IllegalArgumentException("Member with email '" + email + "' already exists!");
        }
        
        Member member = new Member(name, email, phone, type);
        members.put(member.getMemberId(), member);
        membersByEmail.put(email, member);
        System.out.println("✓ Member registered successfully: " + member.getMemberId());
        return member;
    }
    
    public Member findById(String memberId) throws MemberNotFoundException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        return member;
    }
    
    public Member findByEmail(String email) throws MemberNotFoundException {
        Member member = membersByEmail.get(email);
        if (member == null) {
            throw new MemberNotFoundException("Email: " + email);
        }
        return member;
    }
    
    public Collection<Member> getAllMembers() {
        return members.values();
    }
    
    public void updateMember(String memberId, Member updatedMember) throws MemberNotFoundException {
        if (!members.containsKey(memberId)) {
            throw new MemberNotFoundException(memberId);
        }
        members.put(memberId, updatedMember);
        System.out.println("✓ Member updated successfully");
    }
    
    public void deleteMember(String memberId) throws MemberNotFoundException {
        Member member = findById(memberId);
        members.remove(memberId);
        membersByEmail.remove(member.getEmail());
        System.out.println("✓ Member deleted successfully");
    }
    
    public List<Member> getMembersWithFines() {
        List<Member> result = new ArrayList<>();
        for (Member member : members.values()) {
            if (member.getOutstandingFine() > 0) {
                result.add(member);
            }
        }
        return result;
    }
    
    public int getTotalMembersCount() {
        return members.size();
    }
}
```

### TransactionService.java

```java
package com.library.services;

import com.library.models.*;
import com.library.exceptions.*;
import java.util.*;

public class TransactionService {
    private List<Transaction> allTransactions;
    private Map<String, List<Transaction>> memberTransactions;
    
    public TransactionService() {
        this.allTransactions = new ArrayList<>();
        this.memberTransactions = new HashMap<>();
    }
    
    public Transaction issueBook(Member member, Book book, BookService bookService) throws LibraryException {
        if (!member.canBorrow()) {
            throw new LibraryException("Member has reached borrowing limit!");
        }
        
        BookCopy availableCopy = book.getAvailableCopy();
        if (availableCopy == null) {
            throw new LibraryException("No available copies of this book!");
        }
        
        Transaction transaction = new Transaction(member.getMemberId(), book.getIsbn(), availableCopy.getCopyId());
        
        book.borrowCopy(availableCopy.getCopyId());
        availableCopy.setBorrowedBy(member.getMemberId());
        availableCopy.setBorrowDate(java.time.LocalDateTime.now());
        
        member.addBorrowRecord(book.getIsbn());
        
        allTransactions.add(transaction);
        memberTransactions.computeIfAbsent(member.getMemberId(), k -> new ArrayList<>()).add(transaction);
        
        System.out.println("✓ Book issued successfully");
        return transaction;
    }
    
    public void returnBook(Transaction transaction, Member member, Book book) throws LibraryException {
        if (transaction.getReturnDate() != null) {
            throw new LibraryException("This book has already been returned!");
        }
        
        transaction.returnBook();
        if (transaction.isOverdue()) {
            member.addFine(transaction.getFineAmount());
        }
        
        BookCopy copy = null;
        for (BookCopy c : book.getCopies()) {
            if (c.getCopyId().equals(transaction.getCopyId())) {
                copy = c;
                break;
            }
        }
        
        if (copy != null) {
            book.returnCopy(copy.getCopyId());
            copy.setStatus(BookCopy.Status.AVAILABLE);
            copy.setBorrowedBy(null);
        }
        
        member.removeBorrowRecord(book.getIsbn());
        System.out.println("✓ Book returned successfully");
    }
    
    public List<Transaction> getMemberTransactions(String memberId) {
        return memberTransactions.getOrDefault(memberId, new ArrayList<>());
    }
    
    public List<Transaction> getActiveBorrowings(String memberId) {
        List<Transaction> active = new ArrayList<>();
        for (Transaction txn : getMemberTransactions(memberId)) {
            if (txn.getReturnDate() == null) {
                active.add(txn);
            }
        }
        return active;
    }
    
    public List<Transaction> getOverdueBooks() {
        List<Transaction> overdue = new ArrayList<>();
        for (Transaction txn : allTransactions) {
            if (txn.isOverdue() && txn.getReturnDate() == null) {
                overdue.add(txn);
            }
        }
        return overdue;
    }
    
    public List<Transaction> getAllTransactions() {
        return allTransactions;
    }
    
    public int getTotalTransactionsCount() {
        return allTransactions.size();
    }
}
```

## Package: com.library.exceptions

### LibraryException.java

```java
package com.library.exceptions;

public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
```

### BookNotFoundException.java

```java
package com.library.exceptions;

public class BookNotFoundException extends LibraryException {
    public BookNotFoundException(String isbn) {
        super("Book with ISBN '" + isbn + "' not found!");
    }
}
```

### MemberNotFoundException.java

```java
package com.library.exceptions;

public class MemberNotFoundException extends LibraryException {
    public MemberNotFoundException(String memberId) {
        super("Member with ID '" + memberId + "' not found!");
    }
}
```

## Package: com.library.main

### LibraryApplication.java

```java
package com.library.main;

import com.library.ui.Menu;
import com.library.persistence.FileManager;

public class LibraryApplication {
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM (LMS) v1.0     ║");
        System.out.println("║   VIT Bhopal University                    ║");
        System.out.println("║   Core Java Programming Project            ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        FileManager.initializeDataDirectory();
        
        Menu menu = new Menu();
        menu.displayMainMenu();
        
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║       Thank you for using LMS!            ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
    }
}
```

---

## Additional Model Classes

### BookCopy.java

```java
package com.library.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class BookCopy implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum Status { AVAILABLE, BORROWED, DAMAGED, LOST }
    
    private String copyId;
    private String isbn;
    private Status status;
    private String borrowedBy;
    private LocalDateTime borrowDate;
    
    public BookCopy(String isbn, Status status) {
        this.copyId = "COPY-" + UUID.randomUUID().toString().substring(0, 8);
        this.isbn = isbn;
        this.status = status;
        this.borrowedBy = null;
        this.borrowDate = null;
    }
    
    public String getCopyId() { return copyId; }
    public String getIsbn() { return isbn; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }
    public LocalDateTime getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDateTime borrowDate) { this.borrowDate = borrowDate; }
}
```

---

## Compilation & Execution

### Compile All Classes
```bash
javac -d out -sourcepath src src/com/library/**/*.java
```

### Run Application
```bash
java -cp out com.library.main.LibraryApplication
```

---

**End of Complete Java Source Code**