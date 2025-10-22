package se.projektarbete.testcontainers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

// Testklass för ProductService – här testar vi logiken mellan controller och repository
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    // Körs innan varje test – rensar databasen så vi börjar "fräscht"
    @BeforeEach
    void clearDatabase() {
        productRepository.deleteAll().block();
    }

    @Test
    @Timeout(5)
    void shouldCreateProductAndRetrieveIt() {
        // Skapar ett DTO-objekt med data för en ny produkt
        ProductValidatorDTO dto = new ProductValidatorDTO(
                "Pears",
                "Delicious pears from the South",
                BigDecimal.valueOf(19.99),
                false
        );

        // Skapar produkten och hämtar den sedan från databasen för att kolla att den sparats
        StepVerifier.create(
                        productService.createNewProduct(dto)
                                .flatMap(product -> productRepository.findById(product.getId()))
                )
                .expectNextMatches(product -> product.getName().equals("Pears"))
                .verifyComplete(); // Allt klart, testet gick igenom
    }

    @Test
    @Timeout(5)
    void shouldDeleteProduct() {
        // Skapar ett DTO-objekt för en ny produkt
        ProductValidatorDTO dto = new ProductValidatorDTO(
                "Bananas",
                "Tropical and sweet",
                BigDecimal.valueOf(29.90),
                true
        );

        // Sparar produkten och tar fram dess id
        Long id = productService.createNewProduct(dto)
                .map(Product::getId)
                .block(); // block() används här bara för testet (inte i riktig kod)

        // Testar att ta bort produkten
        StepVerifier.create(productService.deleteProductById(id))
                .verifyComplete();

        // Kollar att inga produkter finns kvar efter borttagningen
        StepVerifier.create(productService.getAllProducts())
                .expectNextCount(0)
                .verifyComplete();
    }
}
