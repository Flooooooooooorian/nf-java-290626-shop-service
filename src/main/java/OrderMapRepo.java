import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderMapRepo implements OrderRepository {

    private Map<String, Order> orders;

    public OrderMapRepo() {
    }

    public OrderMapRepo(Map<String, Order> orders) {
        this.orders = orders;
    }

    @Override
    public void addOrder(Order order) {
        this.orders.put(order.getId(), order);
    }

    @Override
    public void removeOrderById(String id) {
        orders.remove(id);
    }

    @Override
    public Order getOrderById(String id) {
        return orders.get(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }
}
