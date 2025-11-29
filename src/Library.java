import java.util.*;
import java.time.*;

public class Library {

    private HashMap<Integer, Book> books = new HashMap<>();
    private HashMap<Integer, User> users = new HashMap<>();

    public void loadData() {
        List<String> bookData = FileHandler.readLines("books.txt");
        for (String line : bookData) {
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0]);
            books.put(id, new Book(id, parts[1], parts[2], parts[3], Boolean.parseBoolean(parts[4])));
        }

        List<String> userData = FileHandler.readLines("users.txt");
        for (String line : userData) {
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0]);
            users.put(id, new User(id, parts[1]));
        }
    }

    public void saveBooks() {
        List<String> lines = new ArrayList<>();
        for (Book b : books.values()) lines.add(b.toString());
        FileHandler.writeLines("books.txt", lines);
    }

    public void saveUsers() {
        List<String> lines = new ArrayList<>();
        for (User u : users.values()) lines.add(u.toString());
        FileHandler.writeLines("users.txt", lines);
    }

    // ---------------- ADMIN METHODS ----------------

    public void addBook(Book b) {
        books.put(b.getId(), b);
        saveBooks();
        System.out.println("Book added successfully.");
    }

    public void removeBook(int id) {
        books.remove(id);
        saveBooks();
        System.out.println("Book removed.");
    }

    public void viewBooks() {
        for (Book b : books.values())
            System.out.println(b.getId() + " | " + b.getTitle() + " | " + b.getAuthor() + " | " + b.getGenre() + " | Available: " + b.isAvailable());
    }

    // ---------------- USER METHODS ----------------

    public void registerUser(User u) {
        users.put(u.getUserId(), u);
        saveUsers();
        System.out.println("User registered.");
    }

    public void borrowBook(int userId, int bookId) {
        Book b = books.get(bookId);
        User u = users.get(userId);

        if (b == null || u == null) {
            System.out.println("Invalid User or Book.");
            return;
        }

        if (!b.isAvailable()) {
            System.out.println("Book not available.");
            return;
        }

        u.borrowBook(bookId);
        b.setAvailable(false);
        saveBooks();
        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(int userId, int bookId) {
        User u = users.get(userId);
        Book b = books.get(bookId);

        if (u == null || b == null) {
            System.out.println("Invalid details.");
            return;
        }

        // Fine Calculation
        LocalDate today = LocalDate.now();
        LocalDate borrowDate = u.getBorrowDate();
        long days = Period.between(borrowDate, today).getDays();

        int fine = 0;
        if (days > 7) fine = (int) ((days - 7) * 5);

        System.out.println("Days: " + days + ", Fine: ₹" + fine);

        u.returnBook(bookId);
        b.setAvailable(true);
        saveBooks();
        System.out.println("Book returned.");
    }

    public void recommend(int userId) {
        User u = users.get(userId);
        if (u == null) return;

        HashSet<String> genres = new HashSet<>();

        for (int id : u.getBorrowedBooks())
            genres.add(books.get(id).getGenre());

        System.out.println("Recommended Books:");
        for (Book b : books.values()) {
            if (genres.contains(b.getGenre()) && b.isAvailable())
                System.out.println(b.getTitle() + " (" + b.getGenre() + ")");
        }
    }
}
