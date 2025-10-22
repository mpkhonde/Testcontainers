Produkt-API med Spring Boot och Testcontainers

Ett enkelt projekt där jag har byggt ett API för att hantera produkter.  
Man kan skapa, hämta och ta bort produkter via REST-anrop.


Tekniker jag använt

Spring Boot
Spring WebFlux
R2DBC för reaktiv databas
PostgreSQL
Testcontainers för att testa med riktig databas i Docker
JUnit 5


Kort om projektet

ProductController – hanterar API-anrop
ProductService – logiken mellan controller och databas
ProductRepository – pratar direkt med databasen
Product och ProductValidatorDTO – klasser för datan
Testklasserna testar alla delar med en riktig databas via Testcontainers


Så kör man

Se till att Docker är igång.
Starta projektet t.ex. via IntelliJ eller terminalen.
API:t körs på http://localhost:8080/products

POST /products – lägg till ny produkt
GET /products – hämta alla
DELETE /products/{id}` – ta bort produkt


Tester

Körs med:
bash
mvn test
