package model;

/**
 * Represents a single book in the library.
 */
public class Book {

    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean available;

    public Book(String bookId, String title, String author, String category,
                int publicationYear, boolean available) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publicationYear = publicationYear;
        this.available = available;
    }

    // ---------- Getters ----------
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        return available;
    }

    // ---------- Setters ----------
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Pipe-delimited representation used for saving to / loading from books.txt
     */
    @Override
    public String toString() {
        return bookId + "|" + title + "|" + author + "|" + category + "|"
                + publicationYear + "|" + available;
    }

    /**
     * Recreates a Book from a pipe-delimited line stored in books.txt
     */
    public static Book fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        String id = parts[0];
        String title = parts[1];
        String author = parts[2];
        String category = parts[3];
        int year = Integer.parseInt(parts[4]);
        boolean available = Boolean.parseBoolean(parts[5]);
        return new Book(id, title, author, category, year, available);
    }

    /**
     * Human-friendly display used by the console menu.
     */
    public void displayBook() {
        System.out.printf("%-8s %-30s %-20s %-15s %-6d %-10s%n",
                bookId, title, author, category, publicationYear,
                available ? "Available" : "Issued");
    }
}
