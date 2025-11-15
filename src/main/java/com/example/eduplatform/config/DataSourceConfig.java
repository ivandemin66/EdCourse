package com.example.eduplatform.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.sql.Connection;

@Configuration
public class DataSourceConfig {
    private static final Logger log = LoggerFactory.getLogger(DataSourceConfig.class);

    private HikariDataSource createdHikari;

    @Autowired
    private Environment env;

    @Bean
    @Primary
    public DataSource dataSource() {
        String url = env.getProperty("SPRING_DATASOURCE_URL", env.getProperty("spring.datasource.url"));
        String user = env.getProperty("SPRING_DATASOURCE_USERNAME", env.getProperty("spring.datasource.username", "sa"));
        String pass = env.getProperty("SPRING_DATASOURCE_PASSWORD", env.getProperty("spring.datasource.password", ""));
        String driver = env.getProperty("SPRING_DATASOURCE_DRIVER", env.getProperty("spring.datasource.driver-class-name", "org.h2.Driver"));

        // Try Postgres if URL looks like Postgres and credentials provided
        if (url != null && url.startsWith("jdbc:postgresql")) {
            log.info("Attempting to connect to PostgreSQL: {}", url);
            HikariDataSource pg = new HikariDataSource();
            pg.setJdbcUrl(url);
            pg.setUsername(user);
            pg.setPassword(pass);
            pg.setDriverClassName(driver);
            pg.setMaximumPoolSize(2);
            try (Connection c = pg.getConnection()) {
                log.info("Connected to PostgreSQL, using Postgres datasource.");
                // Set dialect for Hibernate via system property so placeholder ${HIBERNATE_DIALECT} resolves
                System.setProperty("HIBERNATE_DIALECT", "org.hibernate.dialect.PostgreSQLDialect");
                createdHikari = pg;
                return pg;
            } catch (Exception ex) {
                log.warn("Cannot connect to PostgreSQL (will fallback to H2). Error: {}", ex.getMessage());
                try { pg.close(); } catch (Exception ignore) {}
            }
        }

        // Fallback to H2 (in-memory)
        String h2Url = env.getProperty("SPRING_DATASOURCE_URL", "jdbc:h2:mem:appdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL");
        String h2User = env.getProperty("SPRING_DATASOURCE_USERNAME", "sa");
        String h2Pass = env.getProperty("SPRING_DATASOURCE_PASSWORD", "");
        String h2Driver = env.getProperty("SPRING_DATASOURCE_DRIVER", "org.h2.Driver");

        log.info("Using H2 in-memory datasource: {}", h2Url);
        HikariDataSource h2 = new HikariDataSource();
        h2.setJdbcUrl(h2Url);
        h2.setUsername(h2User);
        h2.setPassword(h2Pass);
        h2.setDriverClassName(h2Driver);
        createdHikari = h2;
        // Ensure dialect points to H2 by default
        System.setProperty("HIBERNATE_DIALECT", env.getProperty("HIBERNATE_DIALECT", "org.hibernate.dialect.H2Dialect"));
        return h2;
    }

    @PreDestroy
    public void close() {
        if (createdHikari != null) {
            try { createdHikari.close(); } catch (Exception ignored) {}
        }
    }
}

