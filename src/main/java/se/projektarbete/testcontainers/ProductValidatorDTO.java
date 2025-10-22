package se.projektarbete.testcontainers;

import java.math.BigDecimal;

// DTO = Data Transfer Object
// Den här klassen används för att ta emot data från klienten (t.ex. när man skapar en ny produkt)
public class ProductValidatorDTO {

    private String name;         // produktens namn
    private String description;  // beskrivning av produkten
    private BigDecimal price;    // priset på produkten
    private Boolean inStock;     // om produkten finns i lager eller inte

    // Tom konstruktor (behövs av Spring när data skickas in via JSON)
    public ProductValidatorDTO() {
    }

    // Konstruktor för att enkelt kunna skapa objekt manuellt om man vill
    public ProductValidatorDTO(String name, String description, BigDecimal price, Boolean inStock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.inStock = inStock;
    }

    // Getters – används för att läsa ut värdena
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Boolean getInStock() {
        return inStock;
    }
}
