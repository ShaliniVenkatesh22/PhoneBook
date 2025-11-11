import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, LibraryItem> items;

    public Library() {
        items = new HashMap<>();
    }

    public void addItem(LibraryItem item) {
        items.put(item.getItemId(), item);
        System.out.println("Added item: " + item.getTitle());
    }

    public LibraryItem findItemById(String id) {
        return items.get(id);
    }

    public void displayAllItems() {
        if (items.isEmpty()) {
            System.out.println("No items in the library.");
            return;
        }
        System.out.println("\n--- Library Inventory ---");
        for (LibraryItem item : items.values()) {
            item.displayInfo();
            System.out.println("-----------------------");
        }
    }
}
