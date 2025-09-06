import java.util.ArrayList;
import java.util.Scanner;

class Bookstore {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Book  2. Delete Book  3. List Books  99. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter book info (Title, Author, Pages, ISBN): ");
                    books.add(scanner.nextLine());
                    System.out.println("Book added!");
                }
                case 2 -> {
                    if (books.isEmpty()) {
                        System.out.println("No books to delete.");
                        break;
                    }
                    for (int i = 0; i < books.size(); i++)
                        System.out.println((i + 1) + ". " + books.get(i));
                    System.out.print("Enter book number to delete: ");
                    int i = Integer.parseInt(scanner.nextLine()) - 1;
                    if (i >= 0 && i < books.size()) {
                        books.remove(i);
                        System.out.println("Book deleted!");
                    } else System.out.println("Invalid number.");
                }
                case 3 -> {
                    if (books.isEmpty()) System.out.println("No books available.");
                    else {
                        for (int i = 0; i < books.size(); i++)
                            System.out.println((i + 1) + ". " + books.get(i));
                    }
                }
                case 99 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 99);
    }
}
