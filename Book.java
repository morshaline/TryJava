public class Book {
    String title;
    String author;
    int pages;

    // Constructor 1: Default constructor
    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.pages = 0;
        System.out.println("Default Book created.");
    }

    // Constructor 2: With title and author
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.pages = 100; // A default page count
        System.out.println("Book with title and author created.");
    }

    // Constructor 3: With title, author, and pages
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        System.out.println("Book with title, author, and pages created.");
    }

    // Method to display book details
    public void displayBookDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", Pages: " + pages);
    }

    public static void main(String[] args) {
        // Using Constructor 1
        Book book1 = new Book();
        book1.displayBookDetails(); // Output: Title: Untitled, Author: Unknown, Pages: 0

        System.out.println("-----");

        // Using Constructor 2
        Book book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        book2.displayBookDetails(); // Output: Title: The Great Gatsby, Author: F. Scott Fitzgerald, Pages: 100

        System.out.println("-----");

        // Using Constructor 3
        Book book3 = new Book("1984", "George Orwell", 328);
        book3.displayBookDetails(); // Output: Title: 1984, Author: George Orwell, Pages: 328
    }
}