package se.projektarbete.testcontainers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.math.BigDecimal;

// Testklass för ProductController – testar att API:et funkar som det ska
@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class ProductControllerTest {

    @Autowired
    private WebTestClient webTestClient; // används för att anropa API:t i testerna

    @Autowired
    private ProductRepository productRepository; // pratar direkt med databasen

    // Körs innan varje test – ser till att databasen är tom
    @BeforeEach
    void clean() {
        productRepository.deleteAll().block();
    }

    @Test
    @Timeout(10)
    void shouldCreateAndFetchProduct() {
        // Skapar ett DTO-objekt som vi skickar in till API:t
        ProductValidatorDTO dto = new ProductValidatorDTO(
                "Apple",
                "Crisp and sweet",
                BigDecimal.valueOf(12.99),
                true
        );

        // Skickar en POST-förfrågan till /products för att skapa en ny produkt
        webTestClient.post()
                .uri("/products")
                .bodyValue(dto)
                .exchange()
                .expectStatus().isCreated(); // förväntar oss att statusen blir 201 CREATED

        // Hämtar alla produkter och kollar att den vi skapade finns där
        webTestClient.get()
                .uri("/products")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].name").isEqualTo("Apple"); // kollar att första produkten heter "Apple"
    }

    @Test
    @Timeout(10)
    void shouldDeleteProduct() {
        // Skapar och sparar en produkt direkt i databasen
        Product product = productRepository.save(
                new Product(null, "Pear", "Soft and sweet", BigDecimal.valueOf(14.99), true)
        ).block();

        // Skickar DELETE-förfrågan till /products/{id} för att ta bort den
        webTestClient.delete()
                .uri("/products/" + product.getId())
                .exchange()
                .expectStatus().isNoContent(); // 204 betyder att borttagningen lyckades

        // Kollar att databasen nu är tom
        webTestClient.get()
                .uri("/products")
                .exchange()
                .expectBody()
                .json("[]"); // tom lista = inga produkter kvar
    }
}
