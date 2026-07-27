import model.Book;
import model.Member;
import service.LibraryService;
import utils.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Console entry point. This class only handles the menu and delegates all
 * real work to LibraryService.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryService library = new LibraryService();

        System.out.println("=========================================");
        System.out.println(" Welcome to the Library Management System");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputValidator.readMenuChoice(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    handleAddBook(sc, library);
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    handleSearchBook(sc, library);
                    break;
                case 4:
                    handleUpdateBook(sc, library);
                    break;
                case 5:
                    handleRemoveBook(sc, library);
                    break;
                case 6:
                    handleAddMember(sc, library);
                    break;
                case 7:
                    library.displayMembers();
                    break;
                case 8:
                    handleSearchMember(sc, library);
                    break;
                case 9:
                    handleIssueBook(sc, library);
                    break;
                case 10:
                    handleReturnBook(sc, library);
                    break;
                case 11:
                    library.displayIssuedBooks();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from the menu.");
            }
            System.out.println();
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("---------------- MENU ----------------");
        System.out.println(" 1. Add Book");
        System.out.println(" 2. Display All Books");
        System.out.println(" 3. Search Book (by ID or Title)");
        System.out.println(" 4. Update Book");
        System.out.println(" 5. Remove Book");
        System.out.println(" 6. Register Member");
        System.out.println(" 7. Display All Members");
        System.out.println(" 8. Search Member");
        System.out.println(" 9. Issue Book");
        System.out.println("10. Return Book");
        System.out.println("11. Display Issued Books");
        System.out.println(" 0. Exit");
        System.out.println("---------------------------------------");
    }

    // ---------------- Book handlers ----------------

    private static void handleAddBook(Scanner sc, LibraryService library) {
        System.out.println("--- Add Book ---");
        String id = InputValidator.readNonEmptyLine(sc, "Book ID: ");
        String title = InputValidator.readNonEmptyLine(sc, "Title: ");
        String author = InputValidator.readNonEmptyLine(sc, "Author: ");
        String category = InputValidator.readNonEmptyLine(sc, "Category: ");
        int year = InputValidator.readValidYear(sc, "Publication Year: ");
        library.addBook(id, title, author, category, year);
    }

    private static void handleSearchBook(Scanner sc, LibraryService library) {
        System.out.println("--- Search Book ---");
        System.out.println("1. By ID   2. By Title");
        int mode = InputValidator.readMenuChoice(sc, "Choose search mode: ");
        if (mode == 1) {
            String id = InputValidator.readNonEmptyLine(sc, "Enter Book ID: ");
            Book book = library.searchBookById(id);
            if (book == null) {
                System.out.println("No book found with ID '" + id + "'.");
            } else {
                book.displayBook();
            }
        } else if (mode == 2) {
            String title = InputValidator.readNonEmptyLine(sc, "Enter Title (or part of it): ");
            List<Book> results = library.searchBookByTitle(title);
            if (results.isEmpty()) {
                System.out.println("No books matched '" + title + "'.");
            } else {
                for (Book b : results) {
                    b.displayBook();
                }
            }
        } else {
            System.out.println("Invalid search mode.");
        }
    }

    private static void handleUpdateBook(Scanner sc, LibraryService library) {
        System.out.println("--- Update Book ---");
        String id = InputValidator.readNonEmptyLine(sc, "Book ID to update: ");
        if (library.searchBookById(id) == null) {
            System.out.println("No book found with ID '" + id + "'.");
            return;
        }
        System.out.println("Leave a field blank to keep its current value.");
        System.out.print("New Title: ");
        String title = sc.nextLine();
        System.out.print("New Author: ");
        String author = sc.nextLine();
        System.out.print("New Category: ");
        String category = sc.nextLine();
        System.out.print("New Publication Year (or blank): ");
        String yearInput = sc.nextLine();
        Integer year = InputValidator.isValidYear(yearInput) ? Integer.parseInt(yearInput.trim()) : null;

        library.updateBook(id, title, author, category, year);
    }

    private static void handleRemoveBook(Scanner sc, LibraryService library) {
        System.out.println("--- Remove Book ---");
        String id = InputValidator.readNonEmptyLine(sc, "Book ID to remove: ");
        library.removeBook(id);
    }

    // ---------------- Member handlers ----------------

    private static void handleAddMember(Scanner sc, LibraryService library) {
        System.out.println("--- Register Member ---");
        String id = InputValidator.readNonEmptyLine(sc, "Member ID: ");
        String name = InputValidator.readNonEmptyLine(sc, "Name: ");

        String phone;
        while (true) {
            phone = InputValidator.readNonEmptyLine(sc, "Phone: ");
            if (InputValidator.isValidPhone(phone)) break;
            System.out.println("Invalid phone number. Please try again.");
        }

        String email;
        while (true) {
            email = InputValidator.readNonEmptyLine(sc, "Email: ");
            if (InputValidator.isValidEmail(email)) break;
            System.out.println("Invalid email address. Please try again.");
        }

        library.addMember(id, name, phone, email);
    }

    private static void handleSearchMember(Scanner sc, LibraryService library) {
        System.out.println("--- Search Member ---");
        String id = InputValidator.readNonEmptyLine(sc, "Enter Member ID: ");
        Member member = library.searchMember(id);
        if (member == null) {
            System.out.println("No member found with ID '" + id + "'.");
        } else {
            member.displayMember();
        }
    }

    // ---------------- Issue handlers ----------------

    private static void handleIssueBook(Scanner sc, LibraryService library) {
        System.out.println("--- Issue Book ---");
        String bookId = InputValidator.readNonEmptyLine(sc, "Book ID: ");
        String memberId = InputValidator.readNonEmptyLine(sc, "Member ID: ");
        String issueId = "I" + library.getNextIssueNumber();
        library.issueBook(issueId, bookId, memberId);
    }

    private static void handleReturnBook(Scanner sc, LibraryService library) {
        System.out.println("--- Return Book ---");
        String bookId = InputValidator.readNonEmptyLine(sc, "Book ID: ");
        library.returnBook(bookId);
    }
}
