import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Core business logic for the Library Management System.
 * Implements LibraryOperations and coordinates with FileManager for persistence.
 */
public class Library implements LibraryOperations {
    private ArrayList<Book> books;
    private ArrayList<Student> students;
    private HashMap<Integer, String> issuedBooks;
    private FileManager fileManager;

    public Library() {
        this.fileManager = new FileManager();
        this.books = fileManager.loadBooks();
        this.students = fileManager.loadStudents();
        this.issuedBooks = fileManager.loadIssuedBooks();
    }

    @Override
    public void addBook(Book book) {
        if (searchBook(book.getBookId()) != null) {
            System.out.println("Error: A book with ID " + book.getBookId() + " already exists.");
            return;
        }
        books.add(book);
        fileManager.appendBook(book);
        System.out.println("Book added successfully!");
    }

    @Override
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found in the library.");
            return;
        }
        printBookTableHeader();
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    @Override
    public Book searchBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    @Override
    public boolean updateBook(int bookId, String newTitle, String newAuthor) {
        Book book = searchBook(bookId);
        if (book == null) {
            return false;
        }
        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        fileManager.saveAllBooks(books);
        return true;
    }

    @Override
    public boolean deleteBook(int bookId) {
        Book book = searchBook(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " not found.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Cannot delete book ID " + bookId + " because it is currently issued.");
            return false;
        }
        books.remove(book);
        fileManager.saveAllBooks(books);
        return true;
    }

    @Override
    public void registerStudent(Student student) {
        if (searchStudent(student.getId()) != null) {
            System.out.println("Error: A student with ID " + student.getId() + " is already registered.");
            return;
        }
        students.add(student);
        fileManager.appendStudent(student);
        System.out.println("Student registered successfully!");
    }

    @Override
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-10s %-22s %-25s %-15s%n", "ID", "Name", "Department", "Phone");
        System.out.println("--------------------------------------------------------------------------");
        for (Person person : students) {
            // Runtime polymorphism: calls Student's overridden displayInfo()
            person.displayInfo();
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    @Override
    public Student searchStudent(int studentId) {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        return null;
    }

    @Override
    public boolean issueBook(int studentId, int bookId) {
        Student student = searchStudent(studentId);
        if (student == null) {
            System.out.println("Error: Student with ID " + studentId + " not found.");
            return false;
        }

        Book book = searchBook(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " not found.");
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println("Error: Book '" + book.getTitle() + "' is currently unavailable (already issued).");
            return false;
        }

        String issueDate = LocalDate.now().toString();
        book.setAvailable(false);
        issuedBooks.put(bookId, studentId + "|" + issueDate);

        fileManager.saveAllBooks(books);
        fileManager.appendIssuedBook(bookId, studentId, issueDate);

        System.out.println("Book '" + book.getTitle() + "' issued to " + student.getName() + " on " + issueDate + ".");
        return true;
    }

    @Override
    public boolean returnBook(int bookId) {
        if (!issuedBooks.containsKey(bookId)) {
            System.out.println("Error: No active issue record found for Book ID " + bookId + ".");
            return false;
        }

        Book book = searchBook(bookId);
        if (book != null) {
            book.setAvailable(true);
            fileManager.saveAllBooks(books);
        }

        issuedBooks.remove(bookId);
        fileManager.saveAllIssuedBooks(issuedBooks);

        System.out.println("Book ID " + bookId + " returned successfully!");
        return true;
    }

    @Override
    public void viewIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No books are currently issued.");
            return;
        }
        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-12s %-20s %-12s%n",
                "Book ID", "Book Title", "Student ID", "Student Name", "Issue Date");
        System.out.println("----------------------------------------------------------------------------------");
        for (Map.Entry<Integer, String> entry : issuedBooks.entrySet()) {
            int bookId = entry.getKey();
            String[] details = entry.getValue().split("\\|");
            int studentId = Integer.parseInt(details[0]);
            String issueDate = details[1];

            Book book = searchBook(bookId);
            Student student = searchStudent(studentId);

            String bookTitle = (book != null) ? book.getTitle() : "Unknown";
            String studentName = (student != null) ? student.getName() : "Unknown";

            System.out.printf("%-10d %-25s %-12d %-20s %-12s%n",
                    bookId, bookTitle, studentId, studentName, issueDate);
        }
        System.out.println("----------------------------------------------------------------------------------");
    }

    @Override
    public void viewAvailableBooks() {
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                if (!found) {
                    printBookTableHeader();
                    found = true;
                }
                System.out.println(book);
            }
        }
        if (!found) {
            System.out.println("No available books at the moment.");
        } else {
            System.out.println("--------------------------------------------------------------------------");
        }
    }

    private void printBookTableHeader() {
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-10s %-28s %-22s %-12s%n", "Book ID", "Title", "Author", "Status");
        System.out.println("--------------------------------------------------------------------------");
    }
}

