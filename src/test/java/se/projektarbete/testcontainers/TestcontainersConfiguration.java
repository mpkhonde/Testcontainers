package se.projektarbete.testcontainers;

import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.r2dbc.connection.init.ConnectionFactoryInitializer;
import org.springframework.r2dbc.connection.init.ResourceDatabasePopulator;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import static io.r2dbc.spi.ConnectionFactoryOptions.*;

// Testkonfiguration för att köra tester med en riktig Postgres-container via Testcontainers
@TestConfiguration
@EnableR2dbcRepositories(basePackages = "se.projektarbete.testcontainers")
public class TestcontainersConfiguration {

    // Startar upp en Postgres-container med standardinställningar
    @SuppressWarnings("resource")
    private static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>(
            DockerImageName.parse("postgres:16-alpine")
    )
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    static {
        POSTGRES.start(); // startar containern när klassen laddas

        // Skriver ut lite info i konsolen så man ser att allt verkligen startat
        System.out.println("   PostgreSQL Testcontainer är igång!");
        System.out.println("   Databas: " + POSTGRES.getDatabaseName());
        System.out.println("   URL: " + POSTGRES.getJdbcUrl());
        System.out.println("   Användare: " + POSTGRES.getUsername());
        System.out.println("   Lösenord: " + POSTGRES.getPassword());
    }

    // Skapar en ConnectionFactory som kopplar ihop Spring med vår container
    @Primary
    @Bean
    public ConnectionFactory connectionFactory() {
        return ConnectionFactories.get(ConnectionFactoryOptions.builder()
                .option(DRIVER, "postgresql")
                .option(HOST, POSTGRES.getHost())
                .option(PORT, POSTGRES.getFirstMappedPort())
                .option(USER, POSTGRES.getUsername())
                .option(PASSWORD, POSTGRES.getPassword())
                .option(DATABASE, POSTGRES.getDatabaseName())
                .build());
    }

    // Den här körs när testerna startar för att köra upp vårt schema.sql automatiskt
    @Bean
    public ConnectionFactoryInitializer initializer(ConnectionFactory connectionFactory) {
        ConnectionFactoryInitializer initializer = new ConnectionFactoryInitializer();
        initializer.setConnectionFactory(connectionFactory);
        initializer.setDatabasePopulator(
                new ResourceDatabasePopulator(new ClassPathResource("schema.sql"))
        );
        return initializer;
    }
}
