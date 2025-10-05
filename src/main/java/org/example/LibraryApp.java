package org.example;

import java.util.Scanner;

public class LibraryApp {
    public static final Scanner sc = new Scanner(System.in);
    public static final Book[] books = new Book[20];

    public static void main(String[] args) {
        seed();
        runMenu();
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n=== Neighborhood Library ===");
            System.out.println("1) Show Available Books");
            System.out.println("2) Show Checked Out Books");
            System.out.println("3) Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim().toUpperCase();

            switch (choice) {
                case "1" -> showAvailable();
                case "2" -> showCheckedOut();
                case "3", "X", "Q" -> {
                    System.out.println("\nGoodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }

    }

    private static void showAvailable() {
        System.out.println("\n=== Available Books ===");
        System.out.printf("%-3s | %-10s | %s%n", "ID", "CODE", "Title");
        System.out.println("-".repeat(60));

        boolean any = false;
        for (Book b : books) {
            if (b != null && !b.isCheckOut()) {
                System.out.printf("%-3d | %-10s | %s%n", b.getId(), b.getIsbn(), b.getTitle());
                any = true;
        }
    }
        if (!any) {
            System.out.println("No books are currently available.");
            return;
        }

        System.out.println("\nOptions:\nC) Check out a book\nX) Back to Home");
        System.out.print("Choose an option: ");
        String c = sc.nextLine().trim().toUpperCase();
        if (c.equals("C")) handleCheckout();
    }

    private static void handleCheckout() {
        int id = readInt("Enter the ID of the book to check out: ");
        if (id == Integer.MIN_VALUE) return;

        Book book = findById(id);
        if (book == null) {
            System.out.println("No book found with that ID.");
            return;
        }
        if (book.isCheckOut()) {
            System.out.println("That book is already checked out to " + book.getCheckOutTo() + ".");
            return;
        }
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        book.checkOut(name);
        System.out.println("Checked out \"" + book.getTitle() + "\" to " + name + ".");
    }

    // ===== OPTION 2: CHECKED-OUT + CHECK-IN =====
    private static void showCheckedOut() {
        System.out.println("\n=== Checked Out Books ===");
        System.out.printf("%-3s | %-10s | %-35s | %s%n", "ID", "CODE", "Title", "Checked Out To");
        System.out.println("-".repeat(100));

        boolean any = false;
        for (Book b : books) {
            if (b != null && b.isCheckOut()) {
                System.out.printf("%-3d | %-10s | %-35s | %s%n",
                        b.getId(), b.getIsbn(), b.getTitle(), b.getCheckOutTo());
                any = true;
            }
        }
        if (!any) {
            System.out.println("No books are currently checked out.");
            return;
        }

        System.out.println("\nOptions:\nI) Check in a book\nX) Back to Home");
        System.out.print("Choose an option: ");
        String c = sc.nextLine().trim().toUpperCase();
        if (c.equals("I")) handleCheckin();
    }

    private static void handleCheckin() {
        int id = readInt("Enter the ID of the book to check in: ");
        if (id == Integer.MIN_VALUE) return;

        Book book = findById(id);
        if (book == null) {
            System.out.println("No book found with that ID.");
            return;
        }
        if (!book.isCheckOut()) {
            System.out.println("That book is not currently checked out.");
            return;
        }
        book.checkIn();
        System.out.println("Checked in \"" + book.getTitle() + "\" successfully.");
    }

    // ===== HELPERS =====
    private static int readInt(String prompt) {
        System.out.print(prompt);
        String raw = sc.nextLine().trim();
        try { return Integer.parseInt(raw); }
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
            return Integer.MIN_VALUE;
        }
    }

    private static Book findById(int id) {
        for (Book b : books) {
            if (b != null && b.getId() == id) return b;
        }
        return null;
    }

    // Seed with cars & bikes using YOUR constructor order: (checkOutTo, isCheckOut, isbn, title, id)
    private static void seed() {
        books[0] = new Book("", false, "CAR001", "Nissan 350Z", 1);
        books[1] = new Book("", false, "CAR002", "Infiniti G35 Coupe", 2);
        books[2] = new Book("", false, "CAR003", "Toyota Supra", 3);
        books[3] = new Book("", false, "CAR004", "Honda Civic Type R", 4);
        books[4] = new Book("", false, "CAR005", "Mazda RX-7", 5);
        books[5] = new Book("", false, "CAR006", "Ford Mustang GT", 6);
        books[6] = new Book("", false, "CAR007", "Chevrolet Corvette", 7);
        books[7] = new Book("", false, "CAR008", "Dodge Challenger Hellcat", 8);
        books[8] = new Book("", false, "CAR009", "BMW M3", 9);
        books[9] = new Book("", false, "CAR010", "Mercedes AMG GT", 10);

        books[10] = new Book("", false, "BIKE001", "Yamaha R6", 11);
        books[11] = new Book("", false, "BIKE002", "Kawasaki Ninja 650", 12);
        books[12] = new Book("", false, "BIKE003", "Kawasaki ZX-4RR", 13);
        books[13] = new Book("", false, "BIKE004", "Honda CBR600RR", 14);
        books[14] = new Book("", false, "BIKE005", "Suzuki GSX-R750", 15);
        books[15] = new Book("", false, "BIKE006", "Ducati Panigale V4", 16);
        books[16] = new Book("", false, "BIKE007", "BMW S1000RR", 17);
        books[17] = new Book("", false, "BIKE008", "KTM RC 390", 18);
        books[18] = new Book("", false, "BIKE009", "Harley Davidson Street 750", 19);
        books[19] = new Book("", false, "BIKE010", "Triumph Daytona 675", 20);
    }
}