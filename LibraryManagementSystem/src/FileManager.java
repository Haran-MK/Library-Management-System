import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles all file reading, writing, appending, and updating operations
 * for Books, Students, and IssuedBooks using pipe-delimited text files.
 */
public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String BOOKS_FILE = DATA_DIR + File.separator + "Books.txt";
    private static final String STUDENTS_FILE = DATA_DIR + File.separator + "Students.txt";
    private static final String ISSUED_BOOKS_FILE = DATA_DIR + File.separator + "IssuedBooks.txt";

    public FileManager() {
        initializeStorage();
    }

    /**
     * Creates the data directory and required text files if they do not exist.
     */
    private void initializeStorage() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            if (!dir.mkdirs()) {
                System.err.println("Warning: Could not create data directory.");
            }
        }
        createFileIfNotExists(BOOKS_FILE);
        createFileIfNotExists(STUDENTS_FILE);
        createFileIfNotExists(ISSUED_BOOKS_FILE);
    }

    private void createFileIfNotExists(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Error creating file " + filePath + ": " + e.getMessage());
            }
        }
    }

    /**
     * Loads all valid Book records from Books.txt.
     */
    public ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length != 4) {
                    System.err.println("Skipping malformed book record at line " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String title = parts[1].trim();
                    String author = parts[2].trim();
                    boolean available = Boolean.parseBoolean(parts[3].trim());
                    books.add(new Book(id, title, author, available));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping book record with invalid ID at line " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading Books.txt: " + e.getMessage());
        }
        return books;
    }

    /**
     * Appends a single book record to Books.txt.
     */
    public void appendBook(Book book) {
        appendLine(BOOKS_FILE, book.toFileString(), "Books.txt");
    }

    /**
     * Rewrites all book records to Books.txt safely.
     */
    public void saveAllBooks(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE, false))) {
            for (Book book : books) {
                writer.write(book.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving Books.txt: " + e.getMessage());
        }
    }

    /**
     * Loads all valid Student records from Students.txt.
     */
    public ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length != 4) {
                    System.err.println("Skipping malformed student record at line " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String department = parts[2].trim();
                    String phone = parts[3].trim();
                    students.add(new Student(id, name, department, phone));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping student record with invalid ID at line " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading Students.txt: " + e.getMessage());
        }
        return students;
    }

    /**
     * Appends a single student record to Students.txt.
     */
    public void appendStudent(Student student) {
        appendLine(STUDENTS_FILE, student.toFileString(), "Students.txt");
    }

    /**
     * Loads active issued book records from IssuedBooks.txt.
     * Key: bookId, Value: "studentId|issueDate"
     */
    public HashMap<Integer, String> loadIssuedBooks() {
        HashMap<Integer, String> issuedBooks = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ISSUED_BOOKS_FILE))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length != 3) {
                    System.err.println("Skipping malformed issued record at line " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    int bookId = Integer.parseInt(parts[0].trim());
                    int studentId = Integer.parseInt(parts[1].trim());
                    String date = parts[2].trim();
                    issuedBooks.put(bookId, studentId + "|" + date);
                } catch (NumberFormatException e) {
                    System.err.println("Skipping issued record with invalid ID at line " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading IssuedBooks.txt: " + e.getMessage());
        }
        return issuedBooks;
    }

    /**
     * Appends a single issued book record to IssuedBooks.txt.
     */
    public void appendIssuedBook(int bookId, int studentId, String issueDate) {
        appendLine(ISSUED_BOOKS_FILE, bookId + "|" + studentId + "|" + issueDate, "IssuedBooks.txt");
    }

    /**
     * Rewrites all active issued book records to IssuedBooks.txt.
     */
    public void saveAllIssuedBooks(HashMap<Integer, String> issuedBooks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ISSUED_BOOKS_FILE, false))) {
            for (Map.Entry<Integer, String> entry : issuedBooks.entrySet()) {
                writer.write(entry.getKey() + "|" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving IssuedBooks.txt: " + e.getMessage());
        }
    }

    /**
     * Shared helper method to append a single line to a file.
     */
    private void appendLine(String filePath, String content, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(content);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing to " + fileName + ": " + e.getMessage());
        }
    }
}

