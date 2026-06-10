package com.townstamp.service;

import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.List;
import java.util.Map;


//New city created
//↓
//New schema created
//↓
//Liquibase runs immediately for that schema and all the table are allocated to new city automatically
//



@Service
public class CityService {

    private static final Logger logger = LoggerFactory.getLogger(CityService.class);
    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;

    public CityService(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

public void createSchemaForCity(String city) {
    String safeCity = city.replaceAll("[^a-zA-Z0-9_]", "").toLowerCase();
    String schemaName = "schema_" + safeCity;

    try {
        // ✅ Create schema
        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS " + schemaName);
        logger.info("✅ Schema created or already exists: {}", schemaName);

        // ✅ Create base table (optional)
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS " + schemaName + ".users (" +
                "id SERIAL PRIMARY KEY, name TEXT)");

        // ✅ Register in city_registry
        jdbcTemplate.update(
                "INSERT INTO public.city_registry (city_name, schema_name) VALUES (?, ?) " +
                        "ON CONFLICT (city_name) DO NOTHING",
                city, schemaName
        );

        // ✅ Apply Liquibase changelog for that schema
        try (Connection connection = dataSource.getConnection()) {
            connection.setSchema(schemaName);

            Database database = DatabaseFactory.getInstance()
                    .findCorrectDatabaseImplementation(new JdbcConnection(connection));

            Liquibase liquibase = new Liquibase(
                    "db/changelog/tenants/tenants-changelog-master.xml",
                    new ClassLoaderResourceAccessor(),
                    database
            );

            liquibase.update(new Contexts(), new LabelExpression());
            logger.info("✅ Liquibase executed successfully for schema: {}", schemaName);
        }

    } catch (Exception e) {
        logger.error("❌ Failed to create schema or apply Liquibase for {}", schemaName, e);
    }
}

    public List<Map<String, Object>> listAllSchemas() {
        return jdbcTemplate.queryForList(
                "SELECT id, city_name FROM public.city_registry"
        );
    }
}
