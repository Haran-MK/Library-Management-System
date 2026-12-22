# Library Management System (Core Java)

A beginner-friendly, menu-driven console application for managing library books, students, and book issue/return transactions using Core Java, Object-Oriented Programming (OOP), Collections (`ArrayList`, `HashMap`), and File Handling (`BufferedReader`, `BufferedWriter`).

## Project Structure

```text
LibraryManagementSystem/
├── src/
│   ├── Main.java               # Entry point, console menu, and input validation
│   ├── Book.java               # Book model class
│   ├── Person.java             # Abstract parent class for people
│   ├── Student.java            # Student model extending Person
│   ├── LibraryOperations.java  # Interface defining library operations
│   ├── Library.java            # Business logic and CRUD operations
│   └── FileManager.java        # Pipe-delimited file persistence
├── data/
│   ├── Books.txt               # Stored book records
│   ├── Students.txt            # Stored student records
│   └── IssuedBooks.txt         # Active issued book records
└── README.md
```

## OOP Concepts Demonstrated

1. **Encapsulation**: All model fields (`bookId`, `title`, `author`, `isAvailable` in `Book`; `id`, `name` in `Person`; `department`, `phoneNumber` in `Student`) are `private` and accessed via public getters and setters.
2. **Inheritance**: `Student` extends `Person`, inheriting `id` and `name` and adding `department` and `phoneNumber`.
3. **Polymorphism**: `Student` overrides `Person.displayInfo()`, and `Library.viewAllStudents()` iterates over `Person` references to invoke `displayInfo()` at runtime.
4. **Abstraction**: `Person` is an `abstract` class with an abstract `displayInfo()` method, and `LibraryOperations` is an `interface` implemented by `Library`.

## How to Compile and Run

Open a terminal in the `LibraryManagementSystem` directory:

```bash
# Compile
javac -d out src/*.java

# Run
java -cp out Main
```

On Windows PowerShell:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Data Storage Format

Records are stored in `data/` using the pipe (`|`) delimiter:
- `data/Books.txt`: `bookId|title|author|isAvailable`
- `data/Students.txt`: `studentId|name|department|phoneNumber`
- `data/IssuedBooks.txt`: `bookId|studentId|issueDate`

