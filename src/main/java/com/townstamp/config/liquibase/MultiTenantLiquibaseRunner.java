package com.townstamp.config.liquibase;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



//Fetch all existing tenant schemas
//↓
//Run Liquibase on each schema
//↓
//Apply pending migrations (update the already exists tenant city if changes are made in the tables)



@Component
public class MultiTenantLiquibaseRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(MultiTenantLiquibaseRunner.class);
    private final DataSource dataSource;

    public MultiTenantLiquibaseRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        logger.info("🏁 Starting multi-tenant Liquibase runner...");
        List<String> schemas = fetchTenantSchemas();

        for (String schema : schemas) {
            runLiquibaseForSchema(schema);
        }
        logger.info("✅ Liquibase initialization completed for all schemas.");
    }

    private List<String> fetchTenantSchemas() {  //fetches already existing schemas and run the liquibase migration on  each schemas one by one
        List<String> schemas = new ArrayList<>();
        logger.info("Fetching existing tenant schemas...");

        try (Connection connection = dataSource.getConnection();
             ResultSet rs = connection.createStatement()
                     .executeQuery("SELECT schema_name FROM information_schema.schemata WHERE schema_name LIKE 'schema_%'")) {

            while (rs.next()) {
                schemas.add(rs.getString("schema_name"));
            }

            logger.info("Found {} tenant schemas: {}", schemas.size(), schemas);

        } catch (Exception e) {
            logger.error("❌ Error fetching tenant schemas", e);
        }

        return schemas;
    }

    private void runLiquibaseForSchema(String schema) {
        logger.info("🚀 Running Liquibase for schema: {}", schema);

        try (Connection connection = dataSource.getConnection()) {
            connection.setSchema(schema);

            Database database = DatabaseFactory.getInstance()
                    .findCorrectDatabaseImplementation(new JdbcConnection(connection));

            Liquibase liquibase = new Liquibase(
                    "db/changelog/tenants/tenants-changelog-master.xml",
                    new ClassLoaderResourceAccessor(),
                    database
            );

            liquibase.update(new Contexts("init"), new LabelExpression());
            logger.info("✅ Liquibase applied successfully for schema: {}", schema);

        } catch (Exception e) {
            logger.error("❌ Failed Liquibase update for schema: {}", schema, e);
        }
    }
}
