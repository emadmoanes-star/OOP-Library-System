package library;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {

        int choice;

        System.out.println("===== Library Lending System =====");

        do {
            System.out.println("\n1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Search Item by Title");
            System.out.println("8. Show Available Items Only");
            System.out.println("9. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    addMember();
                    break;

                case 3:
                    borrowItem();
                    break;

                case 4:
                    returnItem();
                    break;

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    System.out.print("Enter title to search: ");
                    String keyword = scanner.nextLine();
                    library.searchByTitle(keyword);
                    break;

                case 8:
                    library.listAvailableItems();
                    break;

                case 9:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 9);

        scanner.close();
    }

    // Read integer safely
    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Add Item
    private static void addItem() {

        System.out.println("\nSelect Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Enter type: ");

        try {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            LibraryItem item;

            switch (type) {

                case 1:
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    int pages = readInt("Enter pages: ");

                    item = new Book(title, author, pages);
                    break;

                case 2:
                    int issue = readInt("Enter issue number: ");

                    item = new Magazine(title, issue);
                    break;

                case 3:
                    int runtime = readInt("Enter runtime minutes: ");

                    item = new DVD(title, runtime);
                    break;

                default:
                    System.out.println("Invalid item type.");
                    return;
            }

            library.addItem(item);

            System.out.println(
                    "Item added successfully. ID: " + item.getId()
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    // Add Member
    private static void addMember() {

        try {
            System.out.print("Enter member ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter member name: ");
            String name = scanner.nextLine();

            int maxAllowed = readInt("Enter maximum allowed items: ");

            Member member = new Member(id, name, maxAllowed);

            library.addMember(member);

            System.out.println("Member added successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }

    // Borrow Item
    private static void borrowItem() {

        System.out.print("Member id: ");
        String memberId = scanner.nextLine();

        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.borrowItem(memberId, itemId);

        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    // Return Item
    private static void returnItem() {

        System.out.print("Member id: ");
        String memberId = scanner.nextLine();

        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.returnItem(memberId, itemId);

        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }
}
