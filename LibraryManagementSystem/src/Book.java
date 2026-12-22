/**
 * Represents a book in the library.
 * Demonstrates Encapsulation with private fields and public getters/setters.
 */
public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int bookId, String title, String author, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Formats book data for pipe-delimited file storage.
     */
    public String toFileString() {
        return bookId + "|" + title + "|" + author + "|" + isAvailable;
    }

    @Override
    public String toString() {
        return String.format("%-10d %-28s %-22s %-12s",
                bookId, title, author, (isAvailable ? "Available" : "Issued"));
    }
}

