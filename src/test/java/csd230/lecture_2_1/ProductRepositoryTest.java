package csd230.lecture_2_1;

import com.github.javafaker.Commerce;
import com.github.javafaker.Faker;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
@Transactional(
        propagation = Propagation.NOT_SUPPORTED
)

public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSave() {

        Faker faker = new Faker();

        Commerce cm = faker.commerce();

        com.github.javafaker.Number number =
                faker.number();

        Product newProduct =
                new Product(
                        cm.productName(),
                        cm.material(),
                        number.randomDouble(2, 10, 100)
                );

        productRepository.save(newProduct);

        Long savedProductID =
                newProduct.getId();

        Product product =
                productRepository
                        .findById(savedProductID)
                        .orElseThrow();

        assertEquals(
                savedProductID,
                product.getId()
        );
    }
}