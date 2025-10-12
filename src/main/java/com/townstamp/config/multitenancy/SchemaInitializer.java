package com.townstamp.config.multitenancy;

import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.nio.file.Files;
import java.util.stream.Stream;

@Component
public class SchemaInitializer {

    private final JdbcTemplate jdbcTemplate;

    public SchemaInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void initializeSchema(String schemaName) {
        try {
            executeSqlFile("db/schema-template.sql", schemaName);
            executeSqlFile("db/schema-data.sql", schemaName);
        } catch (IOException e) {
            throw new RuntimeException("Error initializing schema " + schemaName, e);
        }
    }

    private void executeSqlFile(String filePath, String schemaName) throws IOException {
        String sql = Files.readString(new ClassPathResource(filePath).getFile().toPath());
        sql = sql.replace("{{schema_name}}", schemaName);

        // Split by ; to handle multiple SQL statements
        Stream.of(sql.split(";"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .forEach(statement -> {
                    try {
                        jdbcTemplate.execute(statement);
                    } catch (Exception e) {
                        System.err.println("Error executing statement: " + statement + " - " + e.getMessage());
                    }
                });
    }
}

