
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;


public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Elektronika", "Mac", 4500),
                new Product("Elektronika", "iphone 16 pro", 2700),
                new Product("Eylence", "Oyuncag" , 30),
                new Product("Elektronika", "Televizor", 3000),
                new Product("Mebel", "Divan", 1000)

        );

        ProductHandler Handler = new ProductHandler();

        Predicate<Product> filter = product ->
                product.getPrice() >100 && product.getCategory().equals("Elektronika");

        Consumer<Product> print = product ->
                System.out.println(
                                "Mehsul" + product.getName() +
                                "Qiymet" + product.getPrice() +
                                "kateqoriya" + product.getCategory()
                );
        Handler.filterProduct(products,filter,print);



    }
}