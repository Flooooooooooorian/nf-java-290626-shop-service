public enum OrderStatus {
    IN_PROGRESS("Status after the order has been paid and the parcel is still in the warehouse"),
    WAITING_FOR_PAYMENT("123"),
    IN_DELIVERY("1234354"),
    COMPLETED("134135235");

    private final String description;

    private OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
