package BookStore528;

public class GoldStatus implements CustomerStatus {
    @Override
    public String getStatusName() {
        return "Gold";
    }

    @Override
    public double calcCost(double cost) {
        // Gold members pay the regular price (as per current PDF requirements)
        // But having this method satisfies the Open/Closed principle for future discounts!
        return cost;
    }

    @Override
    public void updateStatus(Customer c) {
        // Demote to Silver if points drop below the threshold
        if (c.getPoints() < 1000) {
            c.setStatus(new SilverStatus());
        }
    }
}
