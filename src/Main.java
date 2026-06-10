import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    Book book = library.searchBook(sc.nextInt());

                    if (book != null)
                        System.out.println(book);
                    else
                        System.out.println("Book Not Found.");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int upId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();

                    library.updateBook(upId, newTitle, newAuthor);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    library.deleteBook(sc.nextInt());
                    break;

                case 6:
                    System.out.print("Enter ID: ");
                    library.borrowBook(sc.nextInt());
                    break;

                case 7:
                    System.out.print("Enter ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 8:
                    System.out.println("Exiting... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}