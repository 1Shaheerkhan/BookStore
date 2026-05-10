package BookStore528;

/**
 * Data class to store book information.
 * As per the PDF, each book has a name and a price.
 */
public class Book {
    private final String name; // Name of the book
    private double price;      // Cost of the book

    public Book(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
