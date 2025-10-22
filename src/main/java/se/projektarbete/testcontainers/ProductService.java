package se.projektarbete.testcontainers;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

// Service-lagret – här ligger logiken mellan controllern och databasen
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Konstruktor för att koppla in vårt repository (dependency injection)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Skapar en ny produkt och sparar den i databasen
    public Mono<Product> createNewProduct(ProductValidatorDTO dto) {
        // Gör om DTO:n till ett riktigt Product-objekt
        Product product = new Product(
                null, // id sätts automatiskt av databasen
                dto.getName(),
                dto.getDescription(),
                dto.getPrice(),
                dto.getInStock()
        );

        // Sparar produkten i databasen och returnerar den som Mono
        return productRepository.save(product);
    }

    // Hämtar alla produkter från databasen
    public Flux<Product> getAllProducts() {
        // Reactive typ = skickar flera objekt (Flux istället för lista)
        return productRepository.findAll();
    }

    // Tar bort en produkt baserat på id
    public Mono<Void> deleteProductById(Long id) {
        // Tar bort produkten – om id inte finns så händer inget speciellt
        return productRepository.deleteById(id);
    }
}
