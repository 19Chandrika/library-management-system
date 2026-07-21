# Library Management System

A clean and extensible **Library Management System** designed using Object-Oriented Programming, SOLID principles, and Low-Level Design (LLD) concepts.

## Problem Statement

The system models common library operations:

- Add and manage books
- Register and manage members
- Issue a book to a member
- Return a book
- Track whether a book is available or issued
- Prevent issuing a book that is already issued

## Features

- Add books to the library
- Register members
- Search books by ID
- Search members by ID
- Issue available books
- Prevent duplicate issuance of an unavailable book
- Return issued books
- Track issue history
- Clean separation of model, repository, service, and exception layers
- In-memory data storage using repository abstractions

## Design Overview

The application follows a layered design:

```text
Main
  |
  v
LibraryService
  |
  v
Repositories
  |
  v
Domain Models
```

### Layers

#### Model Layer

Contains the core domain objects:

- `Book`
- `Member`
- `IssueRecord`
- `BookStatus`

#### Repository Layer

Provides data access abstractions:

- `BookRepository`
- `MemberRepository`
- `IssueRecordRepository`

The service layer depends on interfaces rather than concrete implementations.

#### Service Layer

`LibraryService` defines the business operations of the system.

`LibraryServiceImpl` implements:

- Book management
- Member registration
- Book issuing
- Book returning

#### Exception Layer

Custom exceptions are used for meaningful business errors:

- `BookNotFoundException`
- `MemberNotFoundException`
- `BookNotAvailableException`
- `DuplicateEntityException`

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `Book` | Represents a book and its current status |
| `Member` | Represents a registered library member |
| `IssueRecord` | Stores issue and return information |
| `BookStatus` | Defines `AVAILABLE` and `ISSUED` states |
| `BookRepository` | Defines book persistence operations |
| `MemberRepository` | Defines member persistence operations |
| `IssueRecordRepository` | Defines issue record operations |
| `LibraryService` | Defines library business operations |
| `LibraryServiceImpl` | Implements library business rules |
| `Main` | Demonstrates the application |

## SOLID Principles Used

### Single Responsibility Principle

Each class has one primary responsibility.

For example:

- `Book` manages book data.
- `BookRepository` manages book storage operations.
- `LibraryServiceImpl` manages library business rules.

### Open/Closed Principle

The system can be extended with new repository implementations without modifying the service layer.

For example, the current in-memory repository can later be replaced with:

```text
DatabaseBookRepository
```

without changing the service interface.

### Liskov Substitution Principle

Concrete repository implementations can be used wherever their repository interfaces are expected.

### Interface Segregation Principle

Interfaces are focused and specific:

```text
BookRepository
MemberRepository
IssueRecordRepository
```

Instead of creating one large interface containing unrelated operations.

### Dependency Inversion Principle

The service layer depends on repository abstractions:

```java
private final BookRepository bookRepository;
```

It does not directly depend on a concrete storage implementation.

## Project Structure

```text
library-management-system/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── chandrika/
│                   └── library/
│                       │
│                       ├── Main.java
│                       │
│                       ├── model/
│                       │   ├── Book.java
│                       │   ├── BookStatus.java
│                       │   ├── IssueRecord.java
│                       │   └── Member.java
│                       │
│                       ├── repository/
│                       │   ├── BookRepository.java
│                       │   ├── InMemoryBookRepository.java
│                       │   ├── MemberRepository.java
│                       │   ├── InMemoryMemberRepository.java
│                       │   ├── IssueRecordRepository.java
│                       │   └── InMemoryIssueRecordRepository.java
│                       │
│                       ├── service/
│                       │   ├── LibraryService.java
│                       │   └── LibraryServiceImpl.java
│                       │
│                       └── exception/
│                           ├── BookNotFoundException.java
│                           ├── MemberNotFoundException.java
│                           ├── BookNotAvailableException.java
│                           └── DuplicateEntityException.java
│
├── pom.xml
├── README.md
└── .gitignore
```

## Requirements

Install:

- Java 17 or later
- Maven 3.8 or later

Verify installation:

```bash
java -version
mvn -version
```

## How to Run

Clone the repository:

```bash
git clone <YOUR_PUBLIC_GITHUB_REPOSITORY_URL>
cd library-management-system
```

Run the application:

```bash
mvn clean compile exec:java
```

## Sample Operations

The demo application:

1. Adds books
2. Registers members
3. Issues a book
4. Attempts to issue the same book again
5. Returns the book
6. Issues the returned book again

## Sample Output

```text
=== Library Management System ===

Book added successfully: Clean Code
Book added successfully: Effective Java

Member registered successfully: Chandrika

Book issued successfully: Clean Code -> Chandrika

Error: Book is currently issued: B001

Book returned successfully: Clean Code

Book issued successfully: Clean Code -> Chandrika
```

## Future Enhancements

The system can be extended with:

- Database persistence
- REST API using Spring Boot
- Authentication and authorization
- Multiple copies of the same book
- Due dates and fine calculation
- Book reservations
- Search by title, author, or category
- Admin and member roles

## Author

Chandrika Koppad
