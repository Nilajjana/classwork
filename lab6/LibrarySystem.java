
abstract class Publication {
    protected String title;
    protected String author;

    public Publication(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

// Subclass Book
class Book extends Publication {
    private int pageCount;

    public Book(String title, String author, int pageCount) {
        super(title, author);
        this.pageCount = pageCount;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Page Count: " + pageCount);
    }

    public int getPageCount() {
        return pageCount;
    }
}

// Subclass Magazine
class Magazine extends Publication {
    private int issueNumber;

    public Magazine(String title, String author, int issueNumber) {
        super(title, author);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Issue Number: " + issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }
}

// Main class
public class LibrarySystem {
    public static void main(String[] args) {
        // Create an array of Publication references
        Publication[] publications = new Publication[4];

        // Populate the array with Book and Magazine objects
        publications[0] = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180);
        publications[1] = new Magazine("National Geographic", "Various Authors", 202);
        publications[2] = new Book("1984", "George Orwell", 328);
        publications[3] = new Magazine("Time", "Various Authors", 105);

        // Display common details using Publication reference
        System.out.println("Displaying all publications:\n");
        for (Publication publication : publications) {
            publication.displayDetails();
            System.out.println();
        }

        // Access subclass-specific details using casting
        System.out.println("Accessing subclass-specific details:\n");
        for (Publication publication : publications) {
            if (publication instanceof Book) {
                Book book = (Book) publication;
                System.out.println("Book Title: " + book.title + ", Page Count: " + book.getPageCount());
            } else if (publication instanceof Magazine) {
                Magazine magazine = (Magazine) publication;
                System.out.println("Magazine Title: " + magazine.title + ", Issue Number: " + magazine.getIssueNumber());
            }
        }
    }
}