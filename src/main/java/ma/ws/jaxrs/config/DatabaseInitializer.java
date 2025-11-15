package ma.ws.jaxrs.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Configuration
public class DatabaseInitializer {

    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Bean
    @Primary
    public DataSource dataSource() {
        // Créer la base de données avant de créer le DataSource
        createDatabaseIfNotExists();
        
        // Créer et retourner le DataSource normal
        return DataSourceBuilder.create()
                .url(datasourceUrl)
                .username(username)
                .password(password)
                .driverClassName("com.mysql.cj.jdbc.Driver")
                .build();
    }

    private void createDatabaseIfNotExists() {
        try {
            // Extraire l'URL de base sans le nom de la base de données
            String baseUrl = datasourceUrl.substring(0, datasourceUrl.lastIndexOf("/"));
            String databaseName = "sqlbench";

            try (Connection connection = DriverManager.getConnection(baseUrl, username, password);
                 Statement statement = connection.createStatement()) {
                
                // Créer la base de données si elle n'existe pas
                statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + databaseName);
                System.out.println("✓ Database '" + databaseName + "' created or already exists.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error creating database: " + e.getMessage());
            throw new RuntimeException("Failed to create database", e);
        }
    }
}

