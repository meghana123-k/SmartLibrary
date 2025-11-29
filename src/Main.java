import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library lib = new Library();
        lib.loadData();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SmartLibrary Menu ---");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    adminMenu(lib, sc);
                    break;
                case 2:
                    userMenu(lib, sc);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
            }
        }
    }

    static void adminMenu(Library lib, Scanner sc) {
        while (true) {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View Books");
            System.out.println("4. Back");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Author: "); String author = sc.nextLine();
                    System.out.print("Genre: "); String genre = sc.nextLine();
                    lib.addBook(new Book(id, title, author, genre, true));
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    lib.removeBook(sc.nextInt());
                    break;

                case 3:
                    lib.viewBooks();
                    break;

                case 4:
                    return;
            }
        }
    }

    static void userMenu(Library lib, Scanner sc) {
        System.out.print("Enter User ID: ");
        int uid = sc.nextInt();
        sc.nextLine();

        if (uid == 0) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            lib.registerUser(new User((int)(Math.random()*1000), name));
            return;
        }

        while (true) {
            System.out.println("\n--- User Panel ---");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Recommendations");
            System.out.println("4. Back");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    lib.borrowBook(uid, sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    lib.returnBook(uid, sc.nextInt());
                    break;

                case 3:
                    lib.recommend(uid);
                    break;

                case 4:
                    return;
            }
        }
    }
}
