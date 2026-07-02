import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n====== Library Management System ======");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:

                    try {
                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        library.addBook(new Book(id, title, author));

                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }

                    break;

                case 2:

                    try {
                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        library.removeBook(id);

                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Title to Search: ");
                    String title = sc.nextLine();
                    library.searchBook(title);

                    break;

                case 4:

                    library.displayBooks();
                    break;

                case 5:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
