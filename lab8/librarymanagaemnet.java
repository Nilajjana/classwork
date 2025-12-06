import java.util.HashMap;
import java.util.Scanner;

// Custom Exception Classes
class BookNotAvailableException extends Exception {
    public BookNotAvailableException(String message) {
        super(message);
    }
}

class BookNotBorrowedException extends Exception {
    public BookNotBorrowedException(String message) {
        super(message);
    }
}

class BorrowLimitExceededException extends Exception {
    public BorrowLimitExceededException(String message) {
        super(message);
    }
}

// Library Class
class Library {
    private HashMap<String, Integer> books;
    private final int MAX_BORROW_LIMIT = 3;
    private int borrowedBooks = 0;

    public Library() {
        books = new HashMap<>();
        books.put("Java Programming", 2);
        books.put("Python Basics", 3);
        books.put("Data Structures", 1);
    }

    public void borrowBook(String bookName) throws BookNotAvailableException, BorrowLimitExceededException {
        if (borrowedBooks >= MAX_BORROW_LIMIT) {
            throw new BorrowLimitExceededException("You have reached the maximum borrow limit (3 books). Return a book before borrowing more.");
        }
        
        if (!books.containsKey(bookName) || books.get(bookName) == 0) {
            throw new BookNotAvailableException("The book '" + bookName + "' is not available.");
        }
        
        books.put(bookName, books.get(bookName) - 1);
        borrowedBooks++;
        System.out.println("Successfully borrowed: " + bookName);
    }

    public void returnBook(String bookName) throws BookNotBorrowedException {
        if (!books.containsKey(bookName)) {
            throw new BookNotBorrowedException("The book '" + bookName + "' was not borrowed from this library.");
        }
        
        books.put(bookName, books.get(bookName) + 1);
        borrowedBooks--;
        System.out.println("Successfully returned: " + bookName);
    }
}

// Main Class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        
        while (true) {
            System.out.println("\nLibrary System: Choose an option");
            System.out.println("1. Borrow a book");
            System.out.println("2. Return a book");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter book name to borrow: ");
                        String borrowBook = scanner.nextLine();
                        library.borrowBook(borrowBook);
                        break;
                    case 2:
                        System.out.print("Enter book name to return: ");
                        String returnBook = scanner.nextLine();
                        library.returnBook(returnBook);
                        break;
                    case 3:
                        System.out.println("Exiting Library System. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a valid option.");
                }
            } catch (BookNotAvailableException | BorrowLimitExceededException | BookNotBorrowedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}