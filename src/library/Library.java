package library;

import java.util.Map;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class Library {

    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    // Constructor
    public Library() {
        catalog = new LinkedHashMap<>();
        members = new LinkedHashMap<>();
        borrowedIds = new LinkedHashSet<>();
    }

    // Add Item
    public void addItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item cannot be null."
            );
        }

        if (catalog.containsKey(item.getId())) {
            throw new IllegalArgumentException(
                    "Item ID already exists."
            );
        }

        catalog.put(item.getId(), item);
    }

    // Add Member
    public void addMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException(
                    "Member cannot be null."
            );
        }

        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException(
                    "Member ID already exists."
            );
        }

        members.put(member.getMemberId(), member);
    }

    // Borrow Item
    public void borrowItem(
            String memberId, String itemId
    ) throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException(
                    "Member " + memberId + " does not exist."
            );
        }

        if (item == null) {
            throw new LibraryException(
                    "Item " + itemId + " does not exist."
            );
        }

        if (item.isBorrowed() || borrowedIds.contains(itemId)) {
            throw new LibraryException(
                    "Item " + itemId + " is already out."
            );
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException(
                    "Member has reached the borrowing limit."
            );
        }

        member.addBorrowedItem(item);
        item.markBorrowed();
        borrowedIds.add(itemId);

        System.out.println(
                "Borrowed " + itemId + " to " + memberId + "."
        );
    }

    // Return Item
    public void returnItem(
            String memberId, String itemId
    ) throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException(
                    "Member " + memberId + " does not exist."
            );
        }

        if (item == null) {
            throw new LibraryException(
                    "Item " + itemId + " does not exist."
            );
        }

        if (!member.hasBorrowedItem(itemId)) {
            throw new LibraryException(
                    "This member does not hold item " + itemId + "."
            );
        }

        member.removeBorrowedItem(itemId);
        item.markReturned();
        borrowedIds.remove(itemId);

        System.out.println(
                "Returned " + itemId + " successfully."
        );
    }

    // List Catalog
    public void listCatalog() {

        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }

        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }


    // Search Item by Title (Bonus)
    public void searchByTitle(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        boolean found = false;

        String searchText = keyword.trim().toLowerCase();

        System.out.println("\n---------- SEARCH RESULTS ----------");

        for (LibraryItem item : catalog.values()) {

            if (item.getTitle().toLowerCase().contains(searchText)) {
                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching items found.");
        }

        System.out.println("------------------------------------");
    }

    // Show Available Items Only (Bonus)
    public void listAvailableItems() {

        boolean found = false;

        System.out.println("\n---------- AVAILABLE ITEMS ----------");

        for (LibraryItem item : catalog.values()) {

            if (!item.isBorrowed() && !borrowedIds.contains(item.getId())) {
                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available items found.");
        }

        System.out.println("-------------------------------------");
    }


    // Print Report
    public void printReport() {

        Map<String, Integer> itemsByType =
                new LinkedHashMap<>();

        for (LibraryItem item : catalog.values()) {

            itemsByType.merge(
                    item.getType(), 1, Integer::sum
            );
        }

        System.out.println("\n---------- REPORT ----------");

        System.out.println(
                "Total items     : " + catalog.size()
        );

        System.out.println(
                "Currently out   : " + borrowedIds.size()
        );

        System.out.println(
                "Borrowed ids    : " + borrowedIds
        );

        System.out.println(
                "Items by type   : " + itemsByType
        );

        System.out.println(
                "Total created   : "
                        + LibraryItem.getTotalItemsCreated()
        );

        System.out.println("----------------------------");
    }
}
