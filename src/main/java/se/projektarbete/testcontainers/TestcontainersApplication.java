package se.projektarbete.testcontainers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Startklassen för hela Spring Boot-applikationen
// Härifrån körs allt igång när man startar programmet
@SpringBootApplication
public class TestcontainersApplication {

    public static void main(String[] args) {
        // Startar själva Spring-applikationen
        SpringApplication.run(TestcontainersApplication.class, args);
    }
}
