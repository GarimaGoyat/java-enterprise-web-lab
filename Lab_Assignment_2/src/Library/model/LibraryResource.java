package library.model;

public abstract class LibraryResource {
    // Private variables
    private int resourceId;
    private String title;
    private String author;

    // Static variables
    public static String libraryName = "University Central Library";
    private static int resourceCount = 0; // Static object counter

    // Constructor
    public LibraryResource(int resourceId, String title, String author) {
        this.resourceId = resourceId;
        this.title = title;
        this.author = author;
        resourceCount++; // Increment counter on creation
    }

    // Abstract method
    public abstract double calculateFine(int overdueDays);

    // Static method to display total resources
    public static void displayTotalResources() {
        System.out.println("Total Resources Created: " + resourceCount);
    }

    // Public getters
    public int getResourceId() {
        return resourceId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    // Protected method (accessible to subclasses)
    protected String getBaseDetails() {
        return "ID: " + resourceId + " | Title: " + title + " | Author: " + author + " | Library: " + libraryName;
    }
}