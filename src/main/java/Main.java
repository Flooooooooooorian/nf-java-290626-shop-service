import javax.swing.text.html.Option;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Main {

    static void main() {

        Optional emptyOptional = Optional.empty();
        Optional productOptional = Optional.of(new Product("123", "name"));

        Optional nullOptional1 = Optional.ofNullable(null);
        Optional nullOptional2 = Optional.ofNullable(new Product("123", "name"));


        System.out.println(emptyOptional);
        //System.out.println(emptyOptional.get());


        Product p1 = new Product("1234", "name");
        Product p2 = Product.builder()
                .id("12345")
                .build();

//        Product p3 = p2.withName("Test-Name").withId("454545");

        Product p3 = Product.builder()
                .id(p2.id())
                .name(p2.name())
                .build();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);


        Order o1 = new Order();
        Order o2 = new Order("123", List.of(p1, p2), OrderStatus.IN_PROGRESS);
        Order o3 = Order.builder()
                .id("123")
                .status(OrderStatus.IN_DELIVERY)
                .build();
    }
}
