import java.util.List;

public interface OrderRepository {

    void addOrder(Order order);
    void removeOrderById(String id);
    Order getOrderById(String id);
    List<Order> getAllOrders();
}
