package com.library;

import java.util.ArrayList;

class Library {
    // Composition/Aggregation: The Library holds a list of items
    private ArrayList<LibraryItem> items;

    public Library() {
        this.items = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("\n\"" + item.getTitle() + "\" added to the library.");
    }

    // Polymorphism in action: Iterating over the list of base type objects
    public void displayAllItems() {
        if (items.isEmpty()) {
            System.out.println("\n[ Library is Empty ]");
            return;
        }
        System.out.println("\n*** ALL LIBRARY ITEMS ***");
        for (LibraryItem item : items) {
            item.displayDetails(); // Calls the correct displayDetails (Book or DVD)
        }
        System.out.println("*************************\n");
    }

    public LibraryItem findItem(String itemID) {
        for (LibraryItem item : items) {
            if (item.getItemID().equalsIgnoreCase(itemID)) {
                return item;
            }
        }
        return null; // Item not found
    }
}