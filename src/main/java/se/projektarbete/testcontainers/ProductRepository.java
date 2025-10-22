package se.projektarbete.testcontainers;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

// Repository = pratar direkt med databasen
// ReactiveCrudRepository ger oss standardmetoder som save(), findAll(), deleteById() osv
@Repository
public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {
    // Här kan man lägga till egna SQL-liknande metoder senare om man vill
    // (men just nu räcker standardmetoderna bra)
}
