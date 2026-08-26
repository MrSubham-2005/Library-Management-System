import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    // Constructor
    public Library() {

        books = new ArrayList<>();
        members = new ArrayList<>();

    }

    // ==========================
    // Add Book
    // ==========================

    public void addBook(Book book) {

        books.add(book);

        System.out.println("\nBook Added Successfully.");

    }

    // ==========================
    // Register Member
    // ==========================

    public void addMember(Member member) {

        members.add(member);

        System.out.println("\nMember Registered Successfully.");

    }

    // ==========================
    // Search Book by ISBN
    // ==========================

    public Book findBookByISBN(String isbn) {

        for (Book book : books) {

            if (book.getIsbn().equalsIgnoreCase(isbn)) {

                return book;

            }

        }

        return null;

    }

    // ==========================
    // Search Member by ID
    // ==========================

    public Member findMemberById(String memberId) {

        for (Member member : members) {

            if (member.getMemberId().equalsIgnoreCase(memberId)) {

                return member;

            }

        }

        return null;

    }

    // ==========================
    // Search Books
    // ==========================

    public void searchBooks(String keyword) {

        boolean found = false;

        keyword = keyword.toLowerCase();

        System.out.println("\n========== SEARCH RESULTS ==========");

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)
                    || book.getGenre().toLowerCase().contains(keyword)) {

                book.displayBook();

                found = true;

            }

        }

        if (!found) {

            System.out.println("No Book Found.");

        }

    }

    // ==========================
    // Display All Books
    // ==========================

    public void displayAllBooks() {

        if (books.isEmpty()) {

            System.out.println("\nNo Books Available.");

            return;

        }

        System.out.println("\n================ ALL BOOKS ================");

        for (Book book : books) {

            book.displayBook();

        }

    }

    // ==========================
    // Display Available Books
    // ==========================

    public void displayAvailableBooks() {

        boolean found = false;

        System.out.println("\n=========== AVAILABLE BOOKS ===========");

        for (Book book : books) {

            if (book.isAvailable()) {

                book.displayBook();

                found = true;

            }

        }

        if (!found) {

            System.out.println("No Available Books.");

        }

    }

    // ==========================
    // Borrow Book
    // ==========================

    public void borrowBook(String memberId,
                           String isbn) {

        Member member = findMemberById(memberId);

        Book book = findBookByISBN(isbn);

        if (member == null) {

            System.out.println("Member Not Found.");

            return;

        }

        if (book == null) {

            System.out.println("Book Not Found.");

            return;

        }

        if (member.borrowBook(book)) {

            System.out.println("\nBook Borrowed Successfully.");

        }

        else {

            System.out.println("\nBook Already Borrowed.");

        }

    }

    // ==========================
    // Return Book
    // ==========================

    public void returnBook(String memberId,
                           String isbn) {

        Member member = findMemberById(memberId);

        Book book = findBookByISBN(isbn);

        if (member == null) {

            System.out.println("Member Not Found.");

            return;

        }

        if (book == null) {

            System.out.println("Book Not Found.");

            return;

        }

        if (member.returnBook(book)) {

            System.out.println("\nBook Returned Successfully.");

        }

        else {

            System.out.println("\nBook was not borrowed.");

        }

    }

    // ==========================
    // Display Members
    // ==========================

    public void displayMembers() {

        if (members.isEmpty()) {

            System.out.println("\nNo Members Registered.");

            return;

        }

        System.out.println("\n============== MEMBERS ==============");

        for (Member member : members) {

            member.displayMember();

        }

    }

}