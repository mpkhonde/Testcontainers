package se.projektarbete.testcontainers;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

// Klass som representerar en produkt i databasen
@Table("product")
public class Product {

    @Id
    private Long id; // unikt id för produkten
    private String name; // produktens namn
    private String description; // kort beskrivning
    private BigDecimal price; // pris på produkten

    @Column("in_stock")
    private Boolean inStock; // om produkten finns i lager eller inte

    // Tom konstruktor behövs av Spring (standard)
    public Product() {
    }

    // Konstruktor med alla fält (används t.ex. vid skapande av produkt)
    public Product(Long id, String name, String description, BigDecimal price, Boolean inStock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.inStock = inStock;
    }

    // Getters och setters för alla fält
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getInStock() {
        return inStock;
    }

    public void setInStock(Boolean inStock) {
        this.inStock = inStock;
    }

    // En enkel toString för att kunna skriva ut produktinfo i loggar osv
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", inStock=" + inStock +
                '}';
    }
}
