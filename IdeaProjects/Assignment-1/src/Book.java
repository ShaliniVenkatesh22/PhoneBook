public class Book extends LibraryItem implements Borrowable {
    private String author;
    private String borrowedBy; // tracks user who borrowed

    public Book(String id, String title, String author) {
        super(id, title, true);
        this.author = author;
        this.borrowedBy = null;
    }

    @Override
    public void borrowItem(String userId) throws BookNotAvailableException {
        if (!isAvailable) {
            throw new BookNotAvailableException("Book '" + title + "' is already borrowed.");
        }
        isAvailable = false;
        borrowedBy = userId;
        System.out.println(userId + " borrowed: " + title);
    }

    @Override
    public void returnItem(String userId) throws InvalidReturnException {
        if (isAvailable || !userId.equals(borrowedBy)) {
            throw new InvalidReturnException("Invalid return attempt for '" + title + "'.");
        }
        isAvailable = true;
        borrowedBy = null;
        System.out.println(userId + " returned: " + title);
    }

    @Override
    public void displayInfo() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }
}
