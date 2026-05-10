package BookStore528;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Manages the store's lists of books and customers.
 * As per the instructions, the owner has the 'admin/admin' credentials.
 */
public class Owner extends User {
    private final FileHandler files = new FileHandler(); // For reading and writing data
    private final ArrayList<Book> books = new ArrayList<>(); // Store inventory
    private final ArrayList<Customer> customers = new ArrayList<>(); // Registered customers

    public Owner() {
        super("admin", "admin"); // Fixed admin login info from the PDF
    }

    // Loads stored data into the store's lists on start-up
    public void restockArrays() throws IOException {
        books.clear();
        customers.clear();
        books.addAll(files.readBookFile()); // Fetch books from text file
        customers.addAll(files.readCustomerFile()); // Fetch customers from text file
    }

    // Customer list management methods
    public void addCustomer(Customer c){ customers.add(c); }
    public void deleteCustomer(Customer c) { customers.remove(c); }
    public ArrayList<Customer> getCustomers() { return customers; }

    // Book inventory management methods
    public void addBook(Book b) { books.add(b); }
    public void deleteBook(int index) { books.remove(index); }
    public ArrayList<Book> getBooks() { return books; }
}
