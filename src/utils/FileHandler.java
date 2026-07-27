package utils;

import model.Book;
import model.Issue;
import model.Member;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all reading from / writing to the data/*.txt files.
 * LibraryService calls these static methods; nobody else touches the
 * file system directly.
 */
public class FileHandler {

    public static final String BOOKS_FILE = "data/books.txt";
    public static final String MEMBERS_FILE = "data/members.txt";
    public static final String ISSUES_FILE = "data/issues.txt";

    private FileHandler() {
        // utility class, no instances
    }

    /**
     * Makes sure the data directory and the three data files exist so the
     * program can run cleanly on first launch.
     */
    public static void ensureDataFilesExist() {
        new File("data").mkdirs();
        for (String path : new String[]{BOOKS_FILE, MEMBERS_FILE, ISSUES_FILE}) {
            File f = new File(path);
            if (!f.exists()) {
                try {
                    f.createNewFile();
                } catch (IOException e) {
                    System.out.println("Warning: could not create file " + path + " -> " + e.getMessage());
                }
            }
        }
    }

    // ---------------- Books ----------------

    public static List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return books;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    books.add(Book.fromFileString(line));
                } catch (Exception e) {
                    System.out.println("Skipping corrupted book record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
        return books;
    }

    public static void saveBooks(List<Book> books) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                writer.println(b.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // ---------------- Members ----------------

    public static List<Member> loadMembers() {
        List<Member> members = new ArrayList<>();
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) return members;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    members.add(Member.fromFileString(line));
                } catch (Exception e) {
                    System.out.println("Skipping corrupted member record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
        return members;
    }

    public static void saveMembers(List<Member> members) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members) {
                writer.println(m.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    // ---------------- Issues ----------------

    public static List<Issue> loadIssues() {
        List<Issue> issues = new ArrayList<>();
        File file = new File(ISSUES_FILE);
        if (!file.exists()) return issues;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    issues.add(Issue.fromFileString(line));
                } catch (Exception e) {
                    System.out.println("Skipping corrupted issue record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading issues: " + e.getMessage());
        }
        return issues;
    }

    public static void saveIssues(List<Issue> issues) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ISSUES_FILE))) {
            for (Issue i : issues) {
                writer.println(i.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving issues: " + e.getMessage());
        }
    }
}
