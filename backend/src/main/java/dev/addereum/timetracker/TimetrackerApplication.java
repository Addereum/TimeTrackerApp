package dev.addereum.timetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Time Tracker Spring Boot application.
 * Liquibase will automatically run migrations on startup based on
 * the configuration in application.properties.
 *
 * @author Addereum
 * @version 1.0
 * @since 2026-02-21
 */
@SpringBootApplication
public class TimetrackerApplication {

    /**
     * Main method that starts the Spring Boot application.
     * On startup, Spring Boot will:
     * 1. Initialize the database connection
     * 2. Run Liquibase migrations from db/changelog/db.changelog-master.yaml
     * 3. Start the embedded Tomcat server
     *
     * @param args Command line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(TimetrackerApplication.class, args);
    }
}