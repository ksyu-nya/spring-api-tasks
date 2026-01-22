package com.example.demo.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${spring.datasource.username}")
    private String dbUsername;

    @Value("${spring.datasource.password}")
    private String dbPassword;

    @Bean
    public DataSource dataSource () {
        HikariConfig config = new HikariConfig();

        // Основные настройки подключения
        config.setJdbcUrl(dbUrl);
        config.setUsername(dbUsername);
        config.setPassword(dbPassword);
        config.setDriverClassName("org.postgresql.Driver");

        // Настройки пула (оптимальные для разработки)
        config.setPoolName("SpringBootHikariPool");
        config.setMaximumPoolSize(10);           // Максимум соединений
        config.setMinimumIdle(5);                // Минимум свободных
        config.setConnectionTimeout(30000);      // 30 секунд
        config.setIdleTimeout(600000);           // 10 минут
        config.setMaxLifetime(1800000);          // 30 минут
        config.setConnectionTestQuery("SELECT 1"); // Запрос для проверки

        // Дополнительные оптимизации для PostgreSQL
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        return new HikariDataSource(config);
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
