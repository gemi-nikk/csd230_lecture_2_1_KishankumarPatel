package csd230.lecture_2_1;

import com.github.javafaker.Commerce;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final ProductRepository productRepository;

    public Application(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) {

        Faker faker = new Faker();

        Commerce cm = faker.commerce();

        com.github.javafaker.Number number =
                faker.number();

        String name = cm.productName();

        String description = cm.material();

        Product newProduct =
                new Product(
                        name,
                        description,
                        number.randomDouble(2,10,100)
                );

        Product newProduct2 =
                new Product(
                        cm.productName(),
                        cm.material(),
                        number.randomDouble(2,10,100)
                );

        Product newProduct3 =
                new Product(
                        cm.productName(),
                        cm.material(),
                        number.randomDouble(2,10,100)
                );

        Product newProduct4 =
                new Product(
                        cm.productName(),
                        cm.material(),
                        number.randomDouble(2,10,100)
                );

        productRepository.save(newProduct);

        productRepository.save(newProduct2);

        productRepository.save(newProduct3);

        productRepository.save(newProduct4);

        List<Product> allProducts =
                productRepository.findAll();

        allProducts.forEach(System.out::println);

        Optional<Product> productOptional =
                productRepository.findById(1L);

        if(productOptional.isPresent()) {

            Product product = productOptional.get();

            System.out.println(product);
        }

        List<Product> products =
                productRepository.findAllByName(
                        newProduct2.getName());

        products.forEach(System.out::println);

        productRepository.deleteById(1L);

        allProducts = productRepository.findAll();

        allProducts.forEach(System.out::println);
    }
}