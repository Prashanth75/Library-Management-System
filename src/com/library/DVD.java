package com.library;

//Inheritance: DVD also inherits from LibraryItem
class DVD extends LibraryItem {
 private String director;
 private int durationMinutes;

 public DVD(String title, String itemID, String director, int durationMinutes) {
     super(title, itemID);
     this.director = director;
     this.durationMinutes = durationMinutes;
 }

 // Polymorphism: Implementing the abstract method uniquely for DVD
 @Override
 public void displayDetails() {
     System.out.println("\n--- DVD Details ---");
     System.out.println("Title: " + title);
     System.out.println("Item ID: " + itemID);
     System.out.println("Director: " + director);
     System.out.println("Duration: " + durationMinutes + " mins");
     System.out.println("Status: " + (isAvailable ? "Available" : "Checked Out"));
 }
}