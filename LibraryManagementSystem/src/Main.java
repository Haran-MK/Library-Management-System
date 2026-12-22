import java.util.Scanner;

/**
 * Entry point for the Library Management System console application.
 * Handles user interaction, menu navigation, and input validation.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        int choice;

        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    handleAddBook(library);
                    break;
                case 2:
                    library.viewAllBooks();
                    break;
                case 3:
                    handleSearchBook(library);
                    break;
                case 4:
                    handleUpdateBook(library);
                    break;
                case 5:
                    handleDeleteBook(library);
                    break;
                case 6:
                    handleRegisterStudent(library);
                    break;
                case 7:
                    library.viewAllStudents();
                    break;
                case 8:
                    handleSearchStudent(library);
                    break;
                case 9:
                    handleIssueBook(library);
                    break;
                case 10:
                    handleReturnBook(library);
                    break;
                case 11:
                    library.viewIssuedBooks();
                    break;
                case 12:
                    library.viewAvailableBooks();
                    break;
                case 0:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 0 and 12.");
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println();
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Update Book");
        System.out.println("5. Delete Book");
        System.out.println("6. Register Student");
        System.out.println("7. View All Students");
        System.out.println("8. Search Student");
        System.out.println("9. Issue Book");
        System.out.println("10. Return Book");
        System.out.println("11. View Issued Books");
        System.out.println("12. View Available Books");
        System.out.println("0. Exit");
        System.out.println();
        System.out.println("========================================");
    }

    private static void handleAddBook(Library library) {
        int id = readPositiveInt("Enter Book ID: ");
        String title = readNonEmptyString("Enter Book Title: ");
        String author = readNonEmptyString("Enter Author Name: ");
        library.addBook(new Book(id, title, author, true));
    }

    private static void handleSearchBook(Library library) {
        int id = readPositiveInt("Enter Book ID to search: ");
        Book book = library.searchBook(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found.");
        } else {
            System.out.println("Book Found:");
            System.out.println("  ID     : " + book.getBookId());
            System.out.println("  Title  : " + book.getTitle());
            System.out.println("  Author : " + book.getAuthor());
            System.out.println("  Status : " + (book.isAvailable() ? "Available" : "Issued"));
        }
    }

    private static void handleUpdateBook(Library library) {
        int id = readPositiveInt("Enter Book ID to update: ");
        Book existing = library.searchBook(id);
        if (existing == null) {
            System.out.println("Book with ID " + id + " not found.");
            return;
        }
        System.out.println("Current Title: " + existing.getTitle() + " | Current Author: " + existing.getAuthor());
        String newTitle = readNonEmptyString("Enter New Title: ");
        String newAuthor = readNonEmptyString("Enter New Author: ");
        if (library.updateBook(id, newTitle, newAuthor)) {
            System.out.println("Book updated successfully!");
        }
    }

    private static void handleDeleteBook(Library library) {
        int id = readPositiveInt("Enter Book ID to delete: ");
        Book existing = library.searchBook(id);
        if (existing == null) {
            System.out.println("Book with ID " + id + " not found.");
            return;
        }
        System.out.print("Are you sure you want to delete '" + existing.getTitle() + "'? (y/n): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (library.deleteBook(id)) {
                System.out.println("Book deleted successfully!");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void handleRegisterStudent(Library library) {
        int id = readPositiveInt("Enter Student ID: ");
        String name = readNonEmptyString("Enter Student Name: ");
        String department = readNonEmptyString("Enter Department: ");
        String phone = readNonEmptyString("Enter Phone Number: ");
        library.registerStudent(new Student(id, name, department, phone));
    }

    private static void handleSearchStudent(Library library) {
        int id = readPositiveInt("Enter Student ID to search: ");
        Student student = library.searchStudent(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
        } else {
            System.out.println("Student Found:");
            System.out.println("  ID         : " + student.getId());
            System.out.println("  Name       : " + student.getName());
            System.out.println("  Department : " + student.getDepartment());
            System.out.println("  Phone      : " + student.getPhoneNumber());
        }
    }

    private static void handleIssueBook(Library library) {
        int studentId = readPositiveInt("Enter Student ID: ");
        int bookId = readPositiveInt("Enter Book ID: ");
        library.issueBook(studentId, bookId);
    }

    private static void handleReturnBook(Library library) {
        int bookId = readPositiveInt("Enter Book ID to return: ");
        library.returnBook(bookId);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive number greater than 0.");
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}

