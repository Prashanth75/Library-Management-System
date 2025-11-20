package com.library;

//Inheritance: Book inherits from LibraryItem
class Book extends LibraryItem {
 private String author;
 private int pageCount;

 public Book(String title, String itemID, String author, int pageCount) {
     super(title, itemID); // Call to parent class constructor
     this.author = author;
     this.pageCount = pageCount;
 }

 // Polymorphism: Implementing the abstract method from the parent class
 @Override
 public void displayDetails() {
     System.out.println("\n--- Book Details ---");
     System.out.println("Title: " + title);
     System.out.println("Item ID: " + itemID);
     System.out.println("Author: " + author);
     System.out.println("Pages: " + pageCount);
     System.out.println("Status: " + (isAvailable ? "Available" : "Checked Out"));
 }
}