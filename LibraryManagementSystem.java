import java.io.*;
import java.util.*;

// -----------------------------
// Book Class
// -----------------------------
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    @Override
    public String toString() {
        return id + " | " + title + " by " + author + " | " + (isIssued ? "Issued" : "Available");
    }
}

// -----------------------------
// Member Class
// -----------------------------
class Member {
    private int id;
    private String name;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return id + " | " + name;
    }
}

// -----------------------------
// Library Class
// -----------------------------
class Library {
    private List<Book> books;
    private List<Member> members;
    private static final String TEXT_FILE = "library.txt";

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        loadFromText();
    }

    // ------------------ Core Methods ------------------

    public void addBook(String title, String author) {
        int id = books.size() + 1;
        books.add(new Book(id, title, author));
        System.out.println(" Book added successfully!");
    }

    public void showBooks() {
        if (books.isEmpty())
            System.out.println(" No books found.");
        else
            books.forEach(System.out::println);
    }

    public void addMember(String name) {
        int id = members.size() + 1;
        members.add(new Member(id, name));
        System.out.println(" Member added successfully!");
    }

    public void showMembers() {
        if (members.isEmpty())
            System.out.println("👤 No members found.");
        else
            members.forEach(System.out::println);
    }

    public void issueBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                if (!b.isIssued()) {
                    b.issueBook();
                    System.out.println(" Book issued successfully!");
                } else
                    System.out.println(" Book already issued.");
                return;
            }
        }
        System.out.println(" Book not found.");
    }

    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                if (b.isIssued()) {
                    b.returnBook();
                    System.out.println(" Book returned successfully!");
                } else
                    System.out.println(" Book was not issued.");
                return;
            }
        }
        System.out.println(" Book not found.");
    }

    // ------------------ Save & Load ------------------

    public void saveToText() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TEXT_FILE))) {
            pw.println("===== BOOKS =====");
            for (Book b : books)
                pw.println(b);
            pw.println("\n===== MEMBERS =====");
            for (Member m : members)
                pw.println(m);
            System.out.println("💾 Data saved to " + TEXT_FILE);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving data: " + e.getMessage());
        }
    }

    public void loadFromText() {
        File f = new File(TEXT_FILE);
        if (!f.exists())
            return; // start empty if no file
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            boolean inBooks = false, inMembers = false;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equals("===== BOOKS =====")) {
                    inBooks = true;
                    inMembers = false;
                    continue;
                }
                if (line.equals("===== MEMBERS =====")) {
                    inMembers = true;
                    inBooks = false;
                    continue;
                }
                if (line.isEmpty() || line.startsWith("="))
                    continue;
                if (inBooks) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 3) {
                        String title = parts[1].trim();
                        String author = parts[2].replace("by", "").trim();
                        addBook(title, author);
                    }
                } else if (inMembers) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 2) {
                        String name = parts[1].trim();
                        addMember(name);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(" Error loading text data.");
        }
    }
}

// -----------------------------
// Main Class
// -----------------------------
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.println("📖=== LIBRARY MANAGEMENT SYSTEM  ===📖");

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit & Save");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                }
                case 2 -> library.showBooks();
                case 3 -> {
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    library.addMember(name);
                }
                case 4 -> library.showMembers();
                case 5 -> {
                    System.out.print("Enter Book ID to Issue: ");
                    int id = sc.nextInt();
                    library.issueBook(id);
                }
                case 6 -> {
                    System.out.print("Enter Book ID to Return: ");
                    int id = sc.nextInt();
                    library.returnBook(id);
                }
                case 7 -> {
                    library.saveToText();
                    System.out.println("👋 Exiting Program...");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println(" Invalid choice!");
            }
        }
    }
}
