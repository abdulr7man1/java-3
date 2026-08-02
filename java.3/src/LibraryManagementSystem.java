// Import required classes
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Library Management System Class
public class LibraryManagementSystem {

    // Method to display all books
    public static void displayBooks(List<String> bookNames,
                                    List<String> authorNames,
                                    List<Boolean> availabilityStatus) {

        System.out.println("\n========== BOOK LIST ==========");

        for (int i = 0; i < bookNames.size(); i++) {

            System.out.println("Book " + (i + 1));
            System.out.println("Book Name : " + bookNames.get(i));
            System.out.println("Author    : " + authorNames.get(i));

            if (availabilityStatus.get(i)) {
                System.out.println("Status    : Available");
            } else {
                System.out.println("Status    : Unavailable");
            }

            System.out.println("--------------------------------");
        }
    }

    // Method to search for a book
    public static void searchBook(String searchName,
                                  List<String> bookNames) {

        boolean found = false;

        for (String book : bookNames) {

            if (book.equalsIgnoreCase(searchName)) {

                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Book exists in the library.");
        } else {
            System.out.println("Book not found.");
        }
    }

    // Method to borrow a book
    public static void borrowBook(String searchName,
                                  List<String> bookNames,
                                  List<Boolean> availabilityStatus) {

        for (int i = 0; i < bookNames.size(); i++) {

            if (bookNames.get(i).equalsIgnoreCase(searchName)) {

                if (availabilityStatus.get(i)) {

                    availabilityStatus.set(i, false);
                    System.out.println("Book borrowed successfully.");

                } else {

                    System.out.println("Book is already unavailable.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Method to return a book
    public static void returnBook(String searchName,
                                  List<String> bookNames,
                                  List<Boolean> availabilityStatus) {

        for (int i = 0; i < bookNames.size(); i++) {

            if (bookNames.get(i).equalsIgnoreCase(searchName)) {

                availabilityStatus.set(i, true);
                System.out.println("Book returned successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Method to count available and unavailable books
    public static int[] countBooks(List<Boolean> availabilityStatus) {

        int availableBooks = 0;
        int unavailableBooks = 0;

        for (boolean status : availabilityStatus) {

            if (status) {
                availableBooks++;
            } else {
                unavailableBooks++;
            }
        }

        return new int[]{availableBooks, unavailableBooks};
    }

    // Method to display library report
    public static void displayReport(List<String> bookNames,
                                     List<Boolean> availabilityStatus) {

        int[] result = countBooks(availabilityStatus);

        System.out.println("\n========== LIBRARY REPORT ==========");
        System.out.println("Total Books        : " + bookNames.size());
        System.out.println("Available Books    : " + result[0]);
        System.out.println("Unavailable Books  : " + result[1]);
    }

    // Main Method
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        int choice;
        String bookName;

        // Create book lists
        List<String> bookNames = new ArrayList<>();
        List<String> authorNames = new ArrayList<>();
        List<Boolean> availabilityStatus = new ArrayList<>();

        // Add book information
        bookNames.add("Java Programming");
        authorNames.add("James Gosling");
        availabilityStatus.add(true);

        bookNames.add("Python Basics");
        authorNames.add("Guido van Rossum");
        availabilityStatus.add(true);

        bookNames.add("C++ Primer");
        authorNames.add("Stanley Lippman");
        availabilityStatus.add(false);

        bookNames.add("Database Systems");
        authorNames.add("Elmasri");
        availabilityStatus.add(true);

        bookNames.add("Operating Systems");
        authorNames.add("Silberschatz");
        availabilityStatus.add(true);

        bookNames.add("Computer Networks");
        authorNames.add("Andrew Tanenbaum");
        availabilityStatus.add(false);

        bookNames.add("Data Structures");
        authorNames.add("Mark Allen");
        availabilityStatus.add(true);

        bookNames.add("Algorithms");
        authorNames.add("Robert Sedgewick");
        availabilityStatus.add(true);

        bookNames.add("Artificial Intelligence");
        authorNames.add("Stuart Russell");
        availabilityStatus.add(true);

        bookNames.add("Software Engineering");
        authorNames.add("Ian Sommerville");
        availabilityStatus.add(false);

        // Display menu until user exits
        do {

            System.out.println("\n========== LIBRARY MENU ==========");
            System.out.println("1. Display All Books");
            System.out.println("2. Search for a Book");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Display Library Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    displayBooks(bookNames, authorNames, availabilityStatus);
                    break;

                case 2:

                    System.out.print("Enter Book Name: ");
                    bookName = input.nextLine();

                    searchBook(bookName, bookNames);
                    break;

                case 3:

                    System.out.print("Enter Book Name: ");
                    bookName = input.nextLine();

                    borrowBook(bookName, bookNames, availabilityStatus);
                    break;

                case 4:

                    System.out.print("Enter Book Name: ");
                    bookName = input.nextLine();

                    returnBook(bookName, bookNames, availabilityStatus);
                    break;

                case 5:

                    displayReport(bookNames, availabilityStatus);
                    break;

                case 6:

                    System.out.println("Thank you for using the Library Management System.");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        // Close scanner
        input.close();
    }
}