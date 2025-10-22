package se.projektarbete.testcontainers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

// Den här controllern hanterar allt som har med "products" att göra i API:t
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    // Konstruktor – här "injectas" ProductService så vi kan använda den längre ner
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // --- Skapa en ny produkt ---
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Product> createProduct(@RequestBody ProductValidatorDTO dto) {
        // Skickar vidare till service-lagret för att faktiskt skapa produkten
        // (service gör själva logiken, så vi slipper ha det här i controllern)
        return productService.createNewProduct(dto);
    }

    // --- Hämta alla produkter ---
    @GetMapping
    public Flux<Product> getAllProducts() {
        // Hämtar alla produkter från databasen
        // Flux betyder att flera produkter kan skickas "reaktivt" (lite i taget)
        return productService.getAllProducts();
    }

    // --- Ta bort en produkt ---
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteProduct(@PathVariable Long id) {
        // Tar bort en produkt baserat på ID
        // Om inget hittas så händer egentligen inget, men inget kraschar heller
        return productService.deleteProductById(id);
    }
}
