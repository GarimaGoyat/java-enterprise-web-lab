package library.main;

import library.model.Book;
import library.model.DigitalResource;
import library.model.LibraryResource;
import library.service.Printable;
import library.util.InputValidator;

public class Main {
    public static void main(String[] args) {
        
        // i. Create at least five objects and store them in an array
        LibraryResource[] resources = new LibraryResource[5];
        
        resources[0] = createBook(101, "Core Java", "James Gosling");
        resources[1] = createBook(102, "Clean Code", "Robert C. Martin");
        resources[2] = createDigitalResource(103, "Web Application Architecture", "Leon Shklar");
        resources[3] = createBook(104, "Design Patterns", "Erich Gamma");
        resources[4] = createDigitalResource(105, "Advanced SQL", "Alan Beaulieu");

        // iii. Display complete details
        System.out.println("====== Smart Library Resources ======");
        for (LibraryResource resource : resources) {
            if (resource != null && resource instanceof Printable) {
                ((Printable) resource).printDetails();
            }
        }
        System.out.println("=====================================");
        
        // Display static counter
        LibraryResource.displayTotalResources();
        
        System.out.println("=====================================");

        // iv. Calculate total fine of all overdue resources
        // Simulating overdue days for each resource index: {5 days, 0 days, 2 days, -1 (invalid), 10 days}
        int[] overdueDaysData = {5, 0, 2, -1, 10}; 
        double totalFine = 0.0;

        for (int i = 0; i < resources.length; i++) {
            if (resources[i] != null) {
                int days = overdueDaysData[i];
                
                // Validate fine days using the Utility class
                if (InputValidator.isValidFineDays(days)) {
                    double fine = resources[i].calculateFine(days);
                    if (fine > 0) {
                        System.out.println("Resource ID " + resources[i].getResourceId() + " has a fine of Rs. " + fine);
                        totalFine += fine;
                    }
                } else {
                    System.out.println("Invalid overdue days (" + days + ") provided for Resource ID: " + resources[i].getResourceId());
                }
            }
        }
        
        System.out.println("-------------------------------------");
        System.out.println("Total Fine Collected: Rs. " + totalFine);
        System.out.println("=====================================");
    }

    // Helper methods to validate ID before object creation
    private static Book createBook(int id, String title, String author) {
        if (InputValidator.isValidResourceId(id)) {
            return new Book(id, title, author);
        }
        System.out.println("Failed to create Book. Invalid Resource ID: " + id);
        return null;
    }

    private static DigitalResource createDigitalResource(int id, String title, String author) {
        if (InputValidator.isValidResourceId(id)) {
            return new DigitalResource(id, title, author);
        }
        System.out.println("Failed to create Digital Resource. Invalid Resource ID: " + id);
        return null;
    }
}