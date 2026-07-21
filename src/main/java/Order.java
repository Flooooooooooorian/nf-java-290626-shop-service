import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public final class Order {
    private String id;
    //@Setter
    private List<Product> products;
    private OrderStatus status;
}
