package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Represents a single book-issue transaction (a book lent out to a member).
 */
public class Issue {

    // A book must be returned within this many days before a fine starts.
    public static final int LOAN_PERIOD_DAYS = 14;
    // Fine charged per day beyond the loan period.
    public static final double FINE_PER_DAY = 5.0;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    private String issueId;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate returnDate; // null while the book is still out

    public Issue(String issueId, String bookId, String memberId,
                 LocalDate issueDate, LocalDate returnDate) {
        this.issueId = issueId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    // ---------- Getters ----------
    public String getIssueId() {
        return issueId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // ---------- Setters ----------
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the fine owed for this issue as of "asOf" (usually today,
     * or the actual return date once the book has been returned).
     * No fine is owed within the loan period; after that it's
     * FINE_PER_DAY for every day overdue.
     */
    public double calculateFine(LocalDate asOf) {
        LocalDate dueDate = issueDate.plusDays(LOAN_PERIOD_DAYS);
        if (!asOf.isAfter(dueDate)) {
            return 0.0;
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, asOf);
        return overdueDays * FINE_PER_DAY;
    }

    /**
     * Pipe-delimited representation used for saving to / loading from issues.txt
     * returnDate is stored as the literal string "NULL" while the book is out.
     */
    @Override
    public String toString() {
        String returnStr = (returnDate == null) ? "NULL" : returnDate.format(FORMAT);
        return issueId + "|" + bookId + "|" + memberId + "|"
                + issueDate.format(FORMAT) + "|" + returnStr;
    }

    /**
     * Recreates an Issue from a pipe-delimited line stored in issues.txt
     */
    public static Issue fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        String issueId = parts[0];
        String bookId = parts[1];
        String memberId = parts[2];
        LocalDate issueDate = LocalDate.parse(parts[3], FORMAT);
        LocalDate returnDate = parts[4].equals("NULL") ? null : LocalDate.parse(parts[4], FORMAT);
        return new Issue(issueId, bookId, memberId, issueDate, returnDate);
    }

    public void displayIssue() {
        String returnStr = (returnDate == null) ? "Not returned" : returnDate.format(FORMAT);
        System.out.printf("%-8s %-8s %-10s %-12s %-12s%n",
                issueId, bookId, memberId, issueDate.format(FORMAT), returnStr);
    }
}
