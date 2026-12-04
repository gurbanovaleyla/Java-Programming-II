public class ProductWarehouseWithHistory extends ProductWarehouse {
    private ChangeHistory balance;

    public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance) {
        super(productName, capacity);
        this.balance = new ChangeHistory();
        super.addToWarehouse(initialBalance);
        this.balance.add(initialBalance);
    }

    public String history() {
        return this.balance.toString();
    }

    @Override
    public void addToWarehouse(double amount) {
        super.addToWarehouse(amount);
        this.balance.add(getBalance());
    }

    @Override
    public double takeFromWarehouse(double amount) {
        double removed = super.takeFromWarehouse(amount);
        this.balance.add(getBalance());
        return removed;
    }

    public void printAnalysis() {
        System.out.println("Product: " + getName());
        System.out.println("History: " + history());
        System.out.println("Largest amount of product: " + balance.maxValue());
        System.out.println("Smallest amount of product: " + balance.minValue());
        System.out.println("Average: " + balance.average());
    }

}
