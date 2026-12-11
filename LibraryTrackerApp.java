import java.util.*;

public class LibraryTrackerApp {

    static class Book {
        final int id;
        final String title;
        final String author;
        boolean borrowed;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.borrowed = false;
        }

        @Override
        public String toString() {
            String status = borrowed ? "Borrowed" : "Available";
            return "[" + id + "] " + title + " by " + author + " (" + status + ")";
        }
    }

    static class Library {
        private final Map<Integer, Book> books = new LinkedHashMap<>();
        private int nextId = 101;

        void addBook(String title, String author) {
            Book b = new Book(nextId++, title, author);
            books.put(b.id, b);
            System.out.println("Added: " + b);
        }

        void borrowBook(int id) {
            Book b = books.get(id);
            if (b == null) {
                System.out.println("Book ID not found.");
            } else if (b.borrowed) {
                System.out.println("Already borrowed.");
            } else {
                b.borrowed = true;
                System.out.println("Borrowed: " + b.title);
            }
        }

        void returnBook(int id) {
            Book b = books.get(id);
            if (b == null) {
                System.out.println("Book ID not found.");
            } else if (!b.borrowed) {
                System.out.println("Book is not currently borrowed.");
            } else {
                b.borrowed = false;
                System.out.println("Returned: " + b.title);
            }
        }

        void searchByTitle(String query) {
            String q = query.toLowerCase();
            List<Book> matches = new ArrayList<>();
            for (Book b : books.values()) {
                if (b.title.toLowerCase().contains(q) || b.author.toLowerCase().contains(q)) {
                    matches.add(b);
                }
            }
            if (matches.isEmpty()) {
                System.out.println("No matching books.");
            } else {
                matches.forEach(System.out::println);
            }
        }

        void listAll() {
            if (books.isEmpty()) {
                System.out.println("Library is empty.");
                return;
            }
            books.values().forEach(System.out::println);
        }
    }

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book  2. Borrow  3. Return  4. Search  5. List All  6. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Author: ");
                    String author = sc.nextLine().trim();
                    library.addBook(title, author);
                }
                case "2" -> {
                    System.out.print("Book ID to borrow: ");
                    library.borrowBook(Integer.parseInt(sc.nextLine().trim()));
                }
                case "3" -> {
                    System.out.print("Book ID to return: ");
                    library.returnBook(Integer.parseInt(sc.nextLine().trim()));
                }
                case "4" -> {
                    System.out.print("Search title or author: ");
                    library.searchByTitle(sc.nextLine().trim());
                }
                case "5" -> library.listAll();
                case "6" -> {
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}