package library;

public class Magazine extends LibraryItem {

    private int issueNumber;

    // Constructor
    public Magazine(String title, int issueNumber) {
        super(title);
        this.issueNumber = issueNumber;
    }

    // Getter
    public int getIssueNumber() {
        return issueNumber;
    }

    // Setter
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    // Override abstract methods
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}
