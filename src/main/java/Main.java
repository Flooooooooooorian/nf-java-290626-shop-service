import javax.swing.text.html.Option;
import java.util.Objects;
import java.util.Optional;

public class Main {

    static void main() {

        Optional emptyOptional = Optional.empty();
        Optional productOptional = Optional.of(new Product("123", "name"));

        Optional nullOptional1 = Optional.ofNullable(null);
        Optional nullOptional2 = Optional.ofNullable(new Product("123", "name"));


        System.out.println(emptyOptional);
        System.out.println(emptyOptional.get());
    }
}
