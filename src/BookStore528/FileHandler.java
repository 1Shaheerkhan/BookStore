package BookStore528;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Persistence layer for the application.
 * Reads and writes data to 'books.txt' and 'customers.txt'.
 */
public class FileHandler {

    // Overwrites books.txt with the current list of books
    public void bookFileWrite(ArrayList<Book> books) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter("books.txt", false))) {
            for (Book b : books) {
                pw.println(b.getName() + ", " + b.getPrice()); // Stores data separated by ", "
            }
        }
    }

    // Overwrites customers.txt with the current list of customers
    public void customerFileWrite(ArrayList<Customer> customers) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter("customers.txt", false))) {
            for (Customer c : customers) {
                pw.println(c.getUsername() + ", " + c.getPassword() + ", " + c.getPoints());
            }
        }
    }

    // Reads books from the text file into an ArrayList
    public ArrayList<Book> readBookFile() throws IOException {
        File file = new File("books.txt");
        if (!file.exists()) file.createNewFile(); // Makes sure the file exists
        ArrayList<Book> books = new ArrayList<>();
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String[] info = scan.nextLine().split(", ");
                if (info.length == 2) {
                    books.add(new Book(info[0], Double.parseDouble(info[1])));
                }
            }
        }
        return books;
    }

    // Reads customers from the text file into an ArrayList
    public ArrayList<Customer> readCustomerFile() throws IOException {
        File file = new File("customers.txt");
        if (!file.exists()) file.createNewFile();
        ArrayList<Customer> customers = new ArrayList<>();
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String[] info = scan.nextLine().split(", ");
                if (info.length == 3) {
                    Customer c = new Customer(info[0], info[1]);
                    c.setPoints(Integer.parseInt(info[2]));
                    customers.add(c);
                }
            }
        }
        return customers;
    }
}
