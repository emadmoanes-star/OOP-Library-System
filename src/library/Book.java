package library;

public class Book extends LibraryItem {

    private String author;
    private int pages;

    // Constructor
    public Book(String title, String author, int pages) {
        super(title);
        this.author = author;
        this.pages = pages;
    }

    // Getters
    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    // Setters
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    // Override abstract methods
    @Override
    public int getLoanPeriodDays() {
        return 21;
    }

    @Override
    public String getType() {
        return "Book";
    }
}
