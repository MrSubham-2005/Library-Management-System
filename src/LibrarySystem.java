import java.util.Scanner;

public class LibrarySystem {

    private static Library library = new Library();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=========================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("=========================================");

            System.out.println("1. Add New Book");
            System.out.println("2. Register New Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Members");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice : ");

            int choice = getChoice();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    library.displayAllBooks();
                    break;

                case 4:
                    library.displayAvailableBooks();
                    break;

                case 5:
                    searchBooks();
                    break;

                case 6:
                    borrowBook();
                    break;

                case 7:
                    returnBook();
                    break;

                case 8:
                    library.displayMembers();
                    break;

                case 9:
                    running = false;
                    System.out.println("\nThank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        }

        scanner.close();

    }

    // ==========================
    // Add Book
    // ==========================

    private static void addBook() {

        System.out.println("\n========== ADD NEW BOOK ==========");

        System.out.print("Enter ISBN : ");
        String isbn = scanner.nextLine();

        System.out.print("Enter Title : ");
        String title = scanner.nextLine();

        System.out.print("Enter Author : ");
        String author = scanner.nextLine();

        System.out.print("Enter Genre : ");
        String genre = scanner.nextLine();

        Book book = new Book(isbn, title, author, genre);

        library.addBook(book);

    }

    // ==========================
    // Register Member
    // ==========================

    private static void registerMember() {

        System.out.println("\n======= REGISTER MEMBER =======");

        System.out.print("Member ID : ");
        String memberId = scanner.nextLine();

        System.out.print("Name : ");
        String name = scanner.nextLine();

        System.out.print("Contact : ");
        String contact = scanner.nextLine();

        Member member = new Member(memberId, name, contact);

        library.addMember(member);

    }

    // ==========================
    // Menu Validation
    // ==========================

    private static int getChoice() {

        while (true) {

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                if (choice >= 1 && choice <= 9) {

                    return choice;

                }

                System.out.print("Enter between 1-9 : ");

            }

            catch (Exception e) {

                System.out.print("Invalid Input : ");

            }

        }

    }

    // ==========================
    // Search Books
    // ==========================

    private static void searchBooks() {

        System.out.println("\n========== SEARCH BOOKS ==========");

        System.out.print("Enter Title / Author / Genre : ");

        String keyword = scanner.nextLine();

        library.searchBooks(keyword);

    }

    // ==========================
    // Borrow Book
    // ==========================

    private static void borrowBook() {

        System.out.println("\n========== BORROW BOOK ==========");

        System.out.print("Enter Member ID : ");
        String memberId = scanner.nextLine();

        System.out.print("Enter Book ISBN : ");
        String isbn = scanner.nextLine();

        library.borrowBook(memberId, isbn);

    }

    // ==========================
    // Return Book
    // ==========================

    private static void returnBook() {

        System.out.println("\n========== RETURN BOOK ==========");

        System.out.print("Enter Member ID : ");
        String memberId = scanner.nextLine();

        System.out.print("Enter Book ISBN : ");
        String isbn = scanner.nextLine();

        library.returnBook(memberId, isbn);

    }

}