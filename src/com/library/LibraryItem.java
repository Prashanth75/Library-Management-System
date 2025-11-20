package com.library;

// Abstraction: An abstract class defining the blueprint for all items
abstract class LibraryItem {
    // Encapsulation: Protected attributes, accessible only within the class hierarchy
    protected String title;
    protected String itemID;
    protected boolean isAvailable;

    public LibraryItem(String title, String itemID) {
        this.title = title;
        this.itemID = itemID;
        this.isAvailable = true; // Items are available by default
    }

    // Abstraction & Polymorphism: Abstract method to be implemented by subclasses
    public abstract void displayDetails();

    // Encapsulation: Public method to control access to a private attribute
    public String getTitle() {
        return title;
    }

    public String getItemID() {
        return itemID;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Encapsulation: Control behavior
    public void checkOut() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("✅ " + title + " has been checked out.");
        } else {
            System.out.println("❌ " + title + " is currently unavailable.");
        }
    }

    public void returnItem() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("✅ " + title + " has been returned.");
        } else {
            System.out.println("⚠️ " + title + " was already in the library.");
        }
    }
}
