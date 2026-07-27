package service;

import model.Book;
import model.Issue;
import model.Member;
import utils.FileHandler;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds all in-memory data (books, members, issues) and every operation the
 * console menu can trigger. This is the only class that knows the business
 * rules; Main.java just calls into it.
 */
public class LibraryService {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Issue> issuedBooks;

    public LibraryService() {
        FileHandler.ensureDataFilesExist();
        books = new ArrayList<>(FileHandler.loadBooks());
        members = new ArrayList<>(FileHandler.loadMembers());
        issuedBooks = new ArrayList<>(FileHandler.loadIssues());
    }

    // ======================================================
    // BOOK METHODS
    // ======================================================

    /**
     * Adds a new book. Returns false (and prints a message) if the bookId
     * is already in use.
     */
    public boolean addBook(String bookId, String title, String author,
                           String category, int publicationYear) {
        if (searchBookById(bookId) != null) {
            System.out.println("Error: A book with ID '" + bookId + "' already exists.");
            return false;
        }
        Book book = new Book(bookId, title, author, category, publicationYear, true);
        books.add(book);
        FileHandler.saveBooks(books);
        System.out.println("Book added successfully: " + title);
        return true;
    }

    /**
     * Removes a book by ID. Refuses to delete a book that is currently
     * issued out, since that would orphan the issue record.
     */
    public boolean removeBook(String bookId) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Cannot remove book '" + book.getTitle()
                    + "' because it is currently issued out.");
            return false;
        }
        books.remove(book);
        FileHandler.saveBooks(books);
        System.out.println("Book removed successfully: " + book.getTitle());
        return true;
    }

    /**
     * Updates the editable fields of a book. Pass null for any field that
     * should stay unchanged.
     */
    public boolean updateBook(String bookId, String title, String author,
                              String category, Integer publicationYear) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'.");
            return false;
        }
        if (title != null && !title.isEmpty()) book.setTitle(title);
        if (author != null && !author.isEmpty()) book.setAuthor(author);
        if (category != null && !category.isEmpty()) book.setCategory(category);
        if (publicationYear != null) book.setPublicationYear(publicationYear);
        FileHandler.saveBooks(books);
        System.out.println("Book updated successfully.");
        return true;
    }

    public Book searchBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) {
                return b;
            }
        }
        return null;
    }

    public List<Book> searchBookByTitle(String title) {
        List<Book> results = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.printf("%-8s %-30s %-20s %-15s %-6s %-10s%n",
                "ID", "Title", "Author", "Category", "Year", "Status");
        System.out.println("-".repeat(95));
        for (Book b : books) {
            b.displayBook();
        }
    }

    // ======================================================
    // MEMBER METHODS
    // ======================================================

    public boolean addMember(String memberId, String name, String phone, String email) {
        if (searchMember(memberId) != null) {
            System.out.println("Error: A member with ID '" + memberId + "' already exists.");
            return false;
        }
        Member member = new Member(memberId, name, phone, email);
        members.add(member);
        FileHandler.saveMembers(members);
        System.out.println("Member registered successfully: " + name);
        return true;
    }

    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        System.out.printf("%-8s %-20s %-15s %-25s%n", "ID", "Name", "Phone", "Email");
        System.out.println("-".repeat(70));
        for (Member m : members) {
            m.displayMember();
        }
    }

    public Member searchMember(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                return m;
            }
        }
        return null;
    }

    // ======================================================
    // ISSUE METHODS
    // ======================================================

    /**
     * Issues a book to a member, following the blueprint's algorithm:
     * book must exist and be available, member must exist.
     */
    public boolean issueBook(String issueId, String bookId, String memberId) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID '" + bookId + "'.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Book '" + book.getTitle() + "' is already issued out.");
            return false;
        }
        Member member = searchMember(memberId);
        if (member == null) {
            System.out.println("Error: No member found with ID '" + memberId + "'.");
            return false;
        }

        Issue issue = new Issue(issueId, bookId, memberId, LocalDate.now(), null);
        issuedBooks.add(issue);
        book.setAvailable(false);

        FileHandler.saveIssues(issuedBooks);
        FileHandler.saveBooks(books);
        System.out.println("Book '" + book.getTitle() + "' issued to " + member.getName()
                + " on " + issue.getIssueDate() + ".");
        return true;
    }

    /**
     * Returns a book: finds the open issue for that book, calculates any
     * fine owed, marks the book available again, and closes the issue.
     */
    public boolean returnBook(String bookId) {
        Issue openIssue = null;
        for (Issue i : issuedBooks) {
            if (i.getBookId().equalsIgnoreCase(bookId) && i.getReturnDate() == null) {
                openIssue = i;
                break;
            }
        }
        if (openIssue == null) {
            System.out.println("Error: No active issue record found for book ID '" + bookId + "'.");
            return false;
        }

        Book book = searchBookById(bookId);
        LocalDate today = LocalDate.now();
        double fine = openIssue.calculateFine(today);

        openIssue.setReturnDate(today);
        if (book != null) {
            book.setAvailable(true);
        }

        FileHandler.saveIssues(issuedBooks);
        FileHandler.saveBooks(books);

        if (fine > 0) {
            System.out.printf("Book returned. Fine due: %.2f (overdue return).%n", fine);
        } else {
            System.out.println("Book returned successfully. No fine due.");
        }
        return true;
    }

    public void displayIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No issue records yet.");
            return;
        }
        System.out.printf("%-8s %-8s %-10s %-12s %-12s%n",
                "IssueID", "BookID", "MemberID", "IssueDate", "ReturnDate");
        System.out.println("-".repeat(60));
        for (Issue i : issuedBooks) {
            i.displayIssue();
        }
    }

    /**
     * Convenience check used by Main to auto-generate the next numeric ID
     * for issues (issueId isn't something the user needs to type in).
     */
    public int getNextIssueNumber() {
        return issuedBooks.size() + 1;
    }
}
