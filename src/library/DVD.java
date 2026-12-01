package library;

public class DVD extends LibraryItem {

    private int runtimeMinutes;

    // Constructor
    public DVD(String title, int runtimeMinutes) {
        super(title);
        setRuntimeMinutes(runtimeMinutes);
    }

    // Getter
    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    // Setter
    public void setRuntimeMinutes(int runtimeMinutes) {
        if (runtimeMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Runtime must be greater than zero."
            );
        }
        this.runtimeMinutes = runtimeMinutes;
    }

    // Override abstract methods
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }

    @Override
    public String getType() {
        return "DVD";
    }
}
