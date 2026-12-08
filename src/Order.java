public class Order {
    private final String id;
    private final long totalCents;
    private final String customerType;

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Order(String id, long totalCents, String customerType) {
        if (isBlank(id) || totalCents <= 0 || isBlank(customerType)) {
            throw new IllegalArgumentException("Invalid order");
        }
        this.id = id;
        this.totalCents = totalCents;
        this.customerType = customerType;
    }
    public String getId() { return id; }
    public long getTotalCents() { return totalCents; }
    public String getCustomerType() { return customerType; }
}
