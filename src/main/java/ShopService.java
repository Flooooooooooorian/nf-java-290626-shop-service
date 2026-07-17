import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ShopService {

    private ProductRepository productRepository;
    private OrderRepository orderRepository;

    public ShopService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Order createOrder(List<String> productIds) {
        List<Product> productsToOrder = new ArrayList<>();
        for (String productId : productIds) {
            Optional<Product> optionalProduct = productRepository.getProductById(productId);

            if (optionalProduct.isEmpty()) {
                System.out.println("Product: " + productId + " is not available!");
                return null;
            }

            //if (optionalProduct.isPresent()) {
                Product product = optionalProduct.get();
            //}

            productsToOrder.add(product);
        }

        Order newOrder = new Order(UUID.randomUUID().toString(), productsToOrder,OrderStatus.IN_PROGRESS);

        orderRepository.addOrder(newOrder);

        return newOrder;
    }
}
