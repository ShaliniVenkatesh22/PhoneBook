public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        // Create books
        Book b1 = new Book("B101", "The Alchemist", "Paulo Coelho");
        Book b2 = new Book("B102", "1984", "George Orwell");
        Book b3 = new Book("B103", "Clean Code", "Robert C. Martin");

        // Add to library
        library.addItem(b1);
        library.addItem(b2);
        library.addItem(b3);

        // Display all books
        library.displayAllItems();

        System.out.println("\n--- Borrowing & Returning Demo ---");
        try {
            b1.borrowItem("User1");
            b1.borrowItem("User2"); // Should throw BookNotAvailableException
        } catch (BookNotAvailableException e) {
            System.out.println("⚠️ Exception: " + e.getMessage());
        }

        try {
            b1.returnItem("User2"); // Invalid user return
        } catch (InvalidReturnException e) {
            System.out.println("⚠️ Exception: " + e.getMessage());
        }

        try {
            b1.returnItem("User1"); // Valid return
        } catch (InvalidReturnException e) {
            System.out.println("⚠️ Exception: " + e.getMessage());
        }

        // Display library items again
        System.out.println("\n--- Final Library Status ---");
        library.displayAllItems();
    }
}
