import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ProductHandler {

    public void filterProduct(List<Product> products,
                              Predicate<Product> filter,
                              Consumer<Product> consumer){
        for (Product product : products) {
            if (filter.test(product)) {
                consumer.accept(product);
            }
        }

    }
}
