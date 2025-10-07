package com.pluralsight;

import java.util.Scanner;

public class NeighborhoodLibrary {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Make an array to hold books.
        // 2. Add 15 books (5 already checked out).

        Book[] inventory = new Book[15];
        int bookCount = 15;

        inventory[0]  = new Book(1,  "978-0439139601", "Harry Potter and the Goblet of Fire", false, null);
        inventory[1]  = new Book(2,  "978-0061120084", "To Kill a Mockingbird",              true,  "John Doe");
        inventory[2]  = new Book(3,  "978-0451524935", "1984",                               false, null);
        inventory[3]  = new Book(4,  "978-0141439600", "Pride and Prejudice",                true,  "Sarah Smith");
        inventory[4]  = new Book(5,  "978-0307277671", "The Kite Runner",                    false, null);
        inventory[5]  = new Book(6,  "978-0743273565", "The Great Gatsby",                   false, null);
        inventory[6]  = new Book(7,  "978-0385490818", "The Alchemist",                      true,  "Maria Garcia");
        inventory[7]  = new Book(8,  "978-0140283334", "The Art of War",                     false, null);
        inventory[8]  = new Book(9,  "978-0307887443", "Ready Player One",                   false, null);
        inventory[9]  = new Book(10, "978-0307588371", "Gone Girl",                          true,  "Kevin Lee");
        inventory[10] = new Book(11, "978-0385472579", "Zen and the Art of Motorcycle Maintenance", false, null);
        inventory[11] = new Book(12, "978-1593275990", "Eloquent JavaScript",                false, null);
        inventory[12] = new Book(13, "978-1491950357", "Learning Python",                    true,  "Aisha Khan");
        inventory[13] = new Book(14, "978-0134685991", "Effective Java",                     false, null);
        inventory[14] = new Book(15, "978-0596009205", "Head First Design Patterns",         true,  "Chris Brown");


        // Main Menu Loop
        // Repeat forever:
        //   1. Show options: Available Books, Checked Out Books, Exit
        //   2. Get the user's choice
        //   3. Call the matching function
        while (true) {
            System.out.println("\n=== Neighborhood Library ===");
            System.out.println("1 - Show Available Books");
            System.out.println("2 - Show Checked Out Books");
            System.out.println("3 - Exit - Close the application");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runAvailableBooksFlow(scanner, inventory, bookCount);
                    break;
                case "2":
                    showCheckedOutBooks(inventory, bookCount);
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }


    // Show Available Books + Checkout Flow
    // 1. Ask the user for their name
    // 2. Show a list of available books
    // 3. Ask if they want to check out a book (C) or go back (X)
    // 4. If C → asks for book ID
    //     If ID is invalid → ask again
    //     If book is checked out → tell them and ask again
    //     If book is free → check it out and store their name
    private static void runAvailableBooksFlow(Scanner scanner, Book[] inventory, int count) {
        String userName = askForNonEmptyName(scanner);
        if (userName == null) return;

        showAvailableBooks(inventory, count);

        System.out.print("\nPress C to continue to checkout or X to return to the main menu: ");
        String step = scanner.nextLine().trim();
        if (step.equalsIgnoreCase("x")) return;
        if (!step.equalsIgnoreCase("c")) {
            System.out.println("Invalid option. Returning to menu.");
            return;
        }

        while (true) {
            System.out.print("Enter the ID of the book you want to check out (or X to go back): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("x")) return;

            Integer id = tryParseInt(input);
            if (id == null) {
                System.out.println("Invalid ID. Try again.");
                continue;
            }

            Book book = findById(inventory, count, id);
            if (book == null) {
                System.out.println("No book with that ID. Try again.");
                continue;
            }

            if (Boolean.TRUE.equals(book.getCheckedOut())) {
                System.out.printf("❌ That book is already checked out to %s.%n",
                        book.getCheckedOutTo() == null ? "(unknown)" : book.getCheckedOutTo());
                System.out.println("Choose another ID or press X to return.");
                continue;
            }

            // Checkout process
            book.setCheckedOut(true);
            book.setCheckedOutTo(userName);
            System.out.printf("✅ Successfully checked out \"%s\" to %s.%n", book.getTitle(), userName);
            return;
        }
    }

    // Show Available Books
    // Pseudocode:
    // Loop through all books:
    //    - If book is NOT checked out, print its ID, ISBN, and Title
    private static void showAvailableBooks(Book[] inventory, int count) {
        System.out.println("\n--- Available Books ---");
        boolean any = false;
        for (int i = 0; i < count; i++) {
            Book b = inventory[i];
            if (!Boolean.TRUE.equals(b.getCheckedOut())) {
                any = true;
                System.out.printf("ID: %d | ISBN: %s | Title: %s%n",
                        b.getId(), b.getIsbn(), b.getTitle());
            }
        }
        if (!any) System.out.println("No books are currently available.");
    }

    //  Show Checked Out Books
    // Pseudocode:
    // Loop through all books:
    //    - If book IS checked out, print its info and who has it
    private static void showCheckedOutBooks(Book[] inventory, int count) {
        System.out.println("\n--- Checked Out Books ---");
        boolean any = false;
        for (int i = 0; i < count; i++) {
            Book b = inventory[i];
            if (Boolean.TRUE.equals(b.getCheckedOut())) {
                any = true;
                System.out.printf("ID: %d | ISBN: %s | Title: %s | Checked Out To: %s%n",
                        b.getId(), b.getIsbn(), b.getTitle(),
                        b.getCheckedOutTo() == null ? "(unknown)" : b.getCheckedOutTo());
            }
        }
        if (!any) System.out.println("No books are currently checked out.");
    }


    //  Ask for User Name
    // Keep asking until user types a name or presses X to cancel
    private static String askForNonEmptyName(Scanner scanner) {
        while (true) {
            System.out.print("Enter your name (or X to go back): ");
            String name = scanner.nextLine().trim();
            if (name.equalsIgnoreCase("x")) return null;
            if (!name.isEmpty()) return name;
            System.out.println("Name cannot be empty.");
        }
    }


    // Helper: Find Book by ID
    private static Book findById(Book[] inventory, int count, int id) {
        for (int i = 0; i < count; i++) {
            if (inventory[i].getId() == id) return inventory[i];
        }
        return null;
    }


    //  Helper: Safe Integer Parse
    private static Integer tryParseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return null;
        }
    }
}
