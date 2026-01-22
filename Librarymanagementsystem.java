import java.io.*;
import java.util.*;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return id + "," + title + "," + author;
    }
}

public class LibraryManagementSystem {

    static final String FILE_NAME = "books.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. View All Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid input!");
                continue;
            }

            switch (choice) {
                case 1 -> addBook();
                case 2 -> removeBook();
                case 3 -> searchBook();
                case 4 -> viewBooks();
                case 5 -> {
                    System.out.println("✅ Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    // Add Book
    static void addBook() {
        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(id + "," + title + "," + author + "\n");
            fw.close();

            System.out.println("✅ Book added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error adding book!");
        }
    }

    // Remove Book
    static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int removeId = Integer.parseInt(sc.nextLine());

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        boolean found = false;

        try {
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) != removeId) {
                    bw.write(line + "\n");
                } else {
                    found = true;
                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found)
                System.out.println("✅ Book removed successfully!");
            else
                System.out.println("❌ Book not found!");

        } catch (Exception e) {
            System.out.println("❌ Error removing book!");
        }
    }

    // Search Book
    static void searchBook() {
        System.out.print("Enter Book Title to search: ");
        String searchTitle = sc.nextLine().toLowerCase();
        boolean found = false;

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[1].toLowerCase().contains(searchTitle)) {
                    System.out.println("📘 ID: " + data[0] + 
                                       ", Title: " + data[1] + 
                                       ", Author: " + data[2]);
                    found = true;
                }
            }
            br.close();

            if (!found)
                System.out.println("❌ No book found!");

        } catch (Exception e) {
            System.out.println("❌ Error searching book!");
        }
    }

    // View All Books
    static void viewBooks() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            System.out.println("\n📚 Book List:");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + 
                                   ", Title: " + data[1] + 
                                   ", Author: " + data[2]);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("❌ No books available!");
        }
    }
}