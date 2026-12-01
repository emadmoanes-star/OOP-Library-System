package library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private int maxAllowed;

    private final List<LibraryItem> borrowedItems;

    // Constructor
    public Member(String memberId, String name, int maxAllowed) {

        this.borrowedItems = new ArrayList<>();

        setMemberId(memberId);
        setName(name);
        setMaxAllowed(maxAllowed);
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }

    // Setters with validation
    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Member ID cannot be empty."
            );
        }
        this.memberId = memberId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Member name cannot be empty."
            );
        }
        this.name = name.trim();
    }

    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0) {
            throw new IllegalArgumentException(
                    "Maximum allowed items must be positive."
            );
        }

        if (maxAllowed < borrowedItems.size()) {
            throw new IllegalArgumentException(
                    "Limit cannot be less than borrowed items."
            );
        }

        this.maxAllowed = maxAllowed;
    }

    // Get borrowed items count
    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    // Check borrowing availability
    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    // Add borrowed item
    public void addBorrowedItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item cannot be null."
            );
        }

        if (!canBorrowMore()) {
            throw new IllegalStateException(
                    "Member has reached the borrowing limit."
            );
        }

        if (hasBorrowedItem(item.getId())) {
            throw new IllegalArgumentException(
                    "Member already has this item."
            );
        }

        borrowedItems.add(item);
    }

    // Remove borrowed item
    public boolean removeBorrowedItem(String itemId) {

        if (itemId == null || itemId.trim().isEmpty()) {
            return false;
        }

        return borrowedItems.removeIf(
                item -> item.getId().equals(itemId.trim())
        );
    }

    // Check if member has a specific item
    public boolean hasBorrowedItem(String itemId) {

        return borrowedItems.stream()
                .anyMatch(item -> item.getId().equals(itemId));
    }
}
