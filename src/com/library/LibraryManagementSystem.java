package com.library;

import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        
        // Initializing with sample data
        library.addItem(new Book("The Java Programming", "B001", "James Gosling", 800));
        library.addItem(new DVD("The Matrix", "D001", "Wachowskis", 136));
        library.addItem(new Book("OOP Principles", "B002", "Alexandrescu", 450));

        int choice;
        do {
            System.out.println("\n\n===== LIBRARY MENU =====");
            System.out.println("1. Display All Items");
            System.out.println("2. Find Item & Check Out");
            System.out.println("3. Return Item");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            // Input validation is omitted for brevity but recommended in real-world apps
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.displayAllItems();
                    break;
                case 2:
                    System.out.print("Enter Item ID to check out: ");
                    String checkoutID = scanner.nextLine();
                    LibraryItem itemToCheckout = library.findItem(checkoutID);

                    if (itemToCheckout != null) {
                        itemToCheckout.displayDetails();
                        itemToCheckout.checkOut();
                    } else {
                        System.out.println("Item with ID " + checkoutID + " not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Item ID to return: ");
                    String returnID = scanner.nextLine();
                    LibraryItem itemToReturn = library.findItem(returnID);
                    
                    if (itemToReturn != null) {
                        itemToReturn.returnItem();
                    } else {
                        System.out.println("Item with ID " + returnID + " not found.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
