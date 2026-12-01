package library;

public abstract class LibraryItem {

    // Private fields
    private String id;
    private String title;
    private boolean borrowed;

    // Static counters
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    // Constructor
    public LibraryItem(String title) {

        setTitle(title);

        this.id = "ITEM-" + nextNumber;
        nextNumber++;

        this.borrowed = false;
        totalItemsCreated++;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    // Borrow and Return methods
    public void markBorrowed() {
        this.borrowed = true;
    }

    public void markReturned() {
        this.borrowed = false;
    }

    // Display item information
    public void displayInfo() {
        System.out.println(
                getId() + " | " + getTitle()
                        + " | " + getType()
                        + " | loan: " + getLoanPeriodDays() + " days"
                        + " | " + (isBorrowed() ? "OUT" : "available")
        );
    }

    public abstract int getLoanPeriodDays();

    public abstract String getType();
}
