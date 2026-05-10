package BookStore528;

/**
 * Base class for all users (Owner and Customer).
 * As per the class diagram, this holds the common login info.
 */
public abstract class User {
    protected String username; //able to be accessed by the main class and the subclasses, or any class in the same package
    protected String password;

    
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
