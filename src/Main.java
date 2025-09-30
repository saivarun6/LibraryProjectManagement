import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Register Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Issued Books");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    library.addBook(new Book(bookId, title, author, qty));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();
                    library.registerMember(new Member(memberId, name, contact));
                    break;

                case 4:
                    library.viewMembers();
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    library.issueBook(bId, mId);
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int rbId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int rmId = sc.nextInt();
                    library.returnBook(rbId, rmId);
                    break;

                case 7:
                    library.viewIssuedBooks();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }

    private void returnBook(int rbId, int rmId) {
    }

    private void registerMember(Member member) {
    }

    private void viewIssuedBooks() {
    }

    private void issueBook(int bId, int mId) {
    }

    private void viewBooks() {
    }

    private void addBook(Book book) {
    }

    private void viewMembers() {
    }
}