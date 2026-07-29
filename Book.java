// Example: Book Class
public class Book {
    // Attributes
    String title;
    String author;
    int pages;
    double price;
    
    // Constructor
    public Book(String title, String author, int pages, double price) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.price = price;
    }
    
    // Methods
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Price: $" + price);
    }
    
    public void read() {
        System.out.println("Reading " + title + " by " + author);
    }
    
    public void applyDiscount(double discountPercent) {
        price = price * (1 - discountPercent / 100);
        System.out.println("Price after discount: $" + price);
    }
    
    public static void main(String[] args) {
        // Creating book objects
        Book book1 = new Book("Java Programming", "John Doe", 500, 45.99);
        Book book2 = new Book("Web Development", "Jane Smith", 350, 39.99);
        
        System.out.println("--- Book 1 ---");
        book1.displayInfo();
        book1.read();
        book1.applyDiscount(10);
        
        System.out.println("\n--- Book 2 ---");
        book2.displayInfo();
        book2.read();
        book2.applyDiscount(15);
    }
}
