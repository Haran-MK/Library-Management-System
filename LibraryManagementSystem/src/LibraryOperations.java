/**
 * Interface defining core library operations.
 * Demonstrates Abstraction.
 */
public interface LibraryOperations {
    void addBook(Book book);
    void viewAllBooks();
    Book searchBook(int bookId);
    boolean updateBook(int bookId, String newTitle, String newAuthor);
    boolean deleteBook(int bookId);

    void registerStudent(Student student);
    void viewAllStudents();
    Student searchStudent(int studentId);

    boolean issueBook(int studentId, int bookId);
    boolean returnBook(int bookId);
    void viewIssuedBooks();
    void viewAvailableBooks();
}

