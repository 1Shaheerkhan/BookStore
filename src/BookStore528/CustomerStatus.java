package BookStore528;

public interface CustomerStatus {
    String getStatusName();
    double calcCost(double cost);
    void updateStatus(Customer c);
}
