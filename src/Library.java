import java.io.*;
import java.util.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private final String FILE_NAME = "books.txt";

    public Library() {
        loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    public void removeBook(int id) {
        boolean found = false;

        Iterator<Book> iterator = books.iterator();

        while (iterator.hasNext()) {
            Book b = iterator.next();

            if (b.getId() == id) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            saveBooks();
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void searchBook(String title) {
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println("------------------------");
                System.out.println("ID : " + b.getId());
                System.out.println("Title : " + b.getTitle());
                System.out.println("Author : " + b.getAuthor());
                found = true;
            }
        }

        if (!found)
            System.out.println("Book not found.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nLibrary Books");
        System.out.println("----------------------------");

        for (Book b : books) {
            System.out.println("ID : " + b.getId());
            System.out.println("Title : " + b.getTitle());
            System.out.println("Author : " + b.getAuthor());
            System.out.println("----------------------------");
        }
    }

    private void saveBooks() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Book b : books) {
                writer.println(b);
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadBooks() {

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                books.add(Book.fromString(sc.nextLine()));
            }

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}
