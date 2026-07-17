import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private List<Product> allProducts = new ArrayList<>();

    public void addProduct(Product newProduct) {
        allProducts.add(newProduct);
    }

    public void removeProduct(Product productToRemove) {
        allProducts.remove(productToRemove);
    }

    public void removeProductById(String id) {
        for (Product product : allProducts) {
            if (product.id().equals(id)) {
                allProducts.remove(product);
                break;
            }
        }
    }

    public List<Product> getAllProducts() {
        return allProducts;
    }

    public Product getProductById(String id) {
        for (Product product : allProducts) {
            if (product.id().equals(id)) {
                return product;
            }
        }

        return null;
    }
}
