
class LibraryManagement {

    String isbn;
    String title;
    String author;

    static int bookCount = 0;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println();
    }

    // Constructor
    LibraryManagement(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        bookCount++;
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Static method
    static void displayCount() {
        System.out.println("Total Number of Books: " + bookCount);
    }

    public static void main(String[] args) {

        LibraryManagement b1 = new LibraryManagement(
                "101", "Java Programming", "James");

        LibraryManagement b2 = new LibraryManagement(
                "102", "Python Basics", "John");

        LibraryManagement b3 = new LibraryManagement(
                "103", "C Programming", "Dennis");

        LibraryManagement b4 = new LibraryManagement(
                "104", "Web Development", "David");

        System.out.println("Book Details:");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        LibraryManagement.displayCount();
    }
}
