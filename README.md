# Library Management System

A simple console-based Java application for managing a library's books, members, and borrowing records.

## Features

- Add, view, search, update, and remove books
- Register and search library members
- Issue books to members
- Return books and calculate overdue fines
- Persist data in text files under the data folder

## Project Structure

```text
src/
  Main.java                 # Console menu entry point
  model/
    Book.java               # Book entity
    Member.java             # Member entity
    Issue.java              # Issue/return transaction entity
  service/
    LibraryService.java     # Core business logic
  utils/
    FileHandler.java       # File I/O for data persistence
    InputValidator.java     # Input validation helpers
```

## Data Files

The application stores its data in:

- data/books.txt
- data/members.txt
- data/issues.txt

These files are created automatically when the program starts.

## Requirements

- Java JDK 8 or higher
- A terminal or IDE that can run Java applications

## How to Run

From the project root, compile and run the application:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

If you are using Windows PowerShell, the equivalent approach is to compile the Java source files from the src folder and then run Main from the output directory.

## Main Menu Options

The console menu provides the following actions:

1. Add Book
2. Display All Books
3. Search Book
4. Update Book
5. Remove Book
6. Register Member
7. Display All Members
8. Search Member
9. Issue Book
10. Return Book
11. Display Issued Books
0. Exit

## Notes

- Book IDs and member IDs should be unique.
- Books that are currently issued cannot be removed.
- Overdue returns generate a fine based on the loan period.

## License

This project is intended for educational and personal use.
