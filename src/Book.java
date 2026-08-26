public class Book {

    private String isbn;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    // Default Constructor
    public Book() {

        this.isbn = "";
        this.title = "";
        this.author = "";
        this.genre = "";
        this.available = true;

    }

    // Parameterized Constructor
    public Book(String isbn,
                String title,
                String author,
                String genre) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = true;

    }

    // Getters

    public String getIsbn() {

        return isbn;

    }

    public String getTitle() {

        return title;

    }

    public String getAuthor() {

        return author;

    }

    public String getGenre() {

        return genre;

    }

    public boolean isAvailable() {

        return available;

    }

    // Setters

    public void setIsbn(String isbn) {

        this.isbn = isbn;

    }

    public void setTitle(String title) {

        this.title = title;

    }

    public void setAuthor(String author) {

        this.author = author;

    }

    public void setGenre(String genre) {

        this.genre = genre;

    }

    public void setAvailable(boolean available) {

        this.available = available;

    }

    // Borrow Book

    public boolean borrowBook() {

        if (available) {

            available = false;

            return true;

        }

        return false;

    }

    // Return Book

    public boolean returnBook() {

        if (!available) {

            available = true;

            return true;

        }

        return false;

    }

    // Display Book Information

    public void displayBook() {

        System.out.println("-----------------------------------------------");

        System.out.println("ISBN      : " + isbn);

        System.out.println("Title     : " + title);

        System.out.println("Author    : " + author);

        System.out.println("Genre     : " + genre);

        System.out.println("Status    : "
                + (available ? "Available" : "Borrowed"));

        System.out.println("-----------------------------------------------");

    }

    @Override
    public String toString() {

        return String.format(
                "%-18s %-25s %-20s %-15s %-12s",
                isbn,
                title,
                author,
                genre,
                available ? "Available" : "Borrowed");

    }

}