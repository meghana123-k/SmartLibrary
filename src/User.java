import java.util.ArrayList;
import java.time.LocalDate;

public class User {
    private int userId;
    private String name;
    private ArrayList<Integer> borrowedBooks = new ArrayList<>();
    private LocalDate borrowDate;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }

    public void borrowBook(int bookId) {
        borrowedBooks.add(bookId);
        borrowDate = LocalDate.now();
    }

    public void returnBook(int bookId) {
        borrowedBooks.remove(Integer.valueOf(bookId));
    }

    public LocalDate getBorrowDate() { return borrowDate; }
    public ArrayList<Integer> getBorrowedBooks() { return borrowedBooks; }

    @Override
    public String toString() {
        return userId + "," + name;
    }
}
