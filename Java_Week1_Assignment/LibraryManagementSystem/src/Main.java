import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Remove Book");
            System.out.println("7. View Available Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    if (id <= 0 || title.trim().isEmpty()
                            || author.trim().isEmpty()) {
                        System.out.println("Invalid book details!");
                    } else {
                        Book book = new Book(id, title, author);
                        library.addBook(book);
                    }
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.println("1. Search by ID");
                    System.out.println("2. Search by Title");
                    System.out.print("Enter choice: ");

                    int searchChoice = sc.nextInt();
                    sc.nextLine();

                    if (searchChoice == 1) {
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();
                        sc.nextLine();

                        library.searchBookById(searchId);

                    } else if (searchChoice == 2) {
                        System.out.print("Enter Book Title: ");
                        String searchTitle = sc.nextLine();

                        library.searchBookByTitle(searchTitle);

                    } else {
                        System.out.println("Invalid search choice!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine().trim();

                    if (studentName.isEmpty()) {
                        System.out.println("Student name cannot be empty!");
                        break;
                    }

                    library.issueBook(issueId, studentName);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    sc.nextLine();

                    library.returnBook(returnId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();
                    sc.nextLine();

                    library.removeBook(removeId);
                    break;

                case 7:
                    library.viewAvailableBooks();
                    break;

                case 8:
                    System.out.println("Thank you for using our Library System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-7.");
            }

        } while (choice != 8);

        sc.close();
    }
}
