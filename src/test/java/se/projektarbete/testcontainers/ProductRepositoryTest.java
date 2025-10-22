package se.projektarbete.testcontainers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;
import org.springframework.context.annotation.Import;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

// Testklass för vårt repository – testar att spara, hämta och ta bort produkter i databasen
@DataR2dbcTest
@Import(TestcontainersConfiguration.class)
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    // Körs före varje test – rensar databasen så vi börjar "rent"
    @BeforeEach
    void clean() {
        productRepository.deleteAll().block();
    }

    @Test
    @Timeout(5)
    void shouldSaveAndFindProduct() {
        // Skapar en ny produkt som vi vill testa att spara
        Product product = new Product(
                null,
                "Mango",
                "Fresh tropical mango",
                BigDecimal.valueOf(14.95),
                true
        );

        // Sparar produkten, hämtar den igen och kollar att allt stämmer
        StepVerifier.create(
                        productRepository.save(product)
                                .flatMap(saved -> productRepository.findById(saved.getId()))
                )
                .expectNextMatches(found ->
                        found.getName().equals("Mango") &&
                                found.getDescription().equals("Fresh tropical mango") &&
                                found.getPrice().compareTo(BigDecimal.valueOf(14.95)) == 0 &&
                                found.getInStock()
                )
                .verifyComplete(); // testet är klart och allt gick bra
    }

    @Test
    @Timeout(5)
    void shouldDeleteProductById() {
        // Skapar en produkt och sparar den
        Product product = new Product(
                null,
                "Orange",
                "Sweet and juicy",
                BigDecimal.valueOf(9.99),
                true
        );

        // Sparar produkten, tar bort den, och kollar att den inte längre finns kvar
        StepVerifier.create(
                        productRepository.save(product)
                                .flatMap(saved -> productRepository.deleteById(saved.getId())
                                        .then(productRepository.findById(saved.getId())))
                )
                .verifyComplete(); // ska inte hitta något efter borttagningen
    }
}
