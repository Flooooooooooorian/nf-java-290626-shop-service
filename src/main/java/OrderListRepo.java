import java.util.List;

public class OrderListRepo implements OrderRepository {

    private List<Order> orders;

    public OrderListRepo() {
    }

    public OrderListRepo(List<Order> orders) {
        this.orders = orders;
    }

    @Override
    public void addOrder(Order order) {
        this.orders.add(order);
    }

    @Override
    public void removeOrderById(String id) {
        for (Order order : this.orders) {
            if (order.getId().equals(id)) {
                this.orders.remove(order);
            }
        }
    }

    @Override
    public Order getOrderById(String id) {
        for (Order order : this.orders) {
            if (order.getId().equals(id)) {
                return order;
            }
        }
        return null;
    }

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }
}
