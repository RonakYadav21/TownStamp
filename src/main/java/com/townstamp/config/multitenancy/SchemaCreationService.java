//package com.townstamp.config.multitenancy;
//
//
//import liquibase.Contexts;
//import liquibase.LabelExpression;
//import liquibase.Liquibase;
//import liquibase.database.Database;
//import liquibase.database.DatabaseFactory;
//import liquibase.database.jvm.JdbcConnection;
//import liquibase.resource.ClassLoaderResourceAccessor;
//import lombok.extern.slf4j.Slf4j;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Service;
//
//import javax.sql.DataSource;
//import java.sql.Connection;
//import java.sql.Statement;
//
//@Slf4j
//@Service
//public class SchemaCreationService {
//
//    private final DataSource dataSource;
//    private final JdbcTemplate jdbcTemplate;
//    private final SchemaInitializer schemaInitializer;
//    private static final Logger logger = LoggerFactory.getLogger(SchemaCreationService.class);
//    public SchemaCreationService(JdbcTemplate jdbcTemplate,SchemaInitializer schemaInitializer,DataSource dataSource) {
//        this.jdbcTemplate = jdbcTemplate;
//        this.schemaInitializer = schemaInitializer;
//        this.dataSource=dataSource;
//
//    }
//
//    public void createSchemaIfNotExists(String city) {
//        try (Connection connection = dataSource.getConnection()) {
//            String schemaName = "schema_" + city.toLowerCase();
//            jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS " + schemaName);
//
//            // ✅ Initialize with tables and data
//            schemaInitializer.initializeSchema(schemaName);
//            logger.info("Create Tenant: Connection get successfully via datasource And About to set Connection on schema:" + schemaName);
//            connection.setSchema(schemaName);
//            logger.info("Schema set:" + schemaName);
//
//            Database database = DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new JdbcConnection(connection));
//
//            Liquibase liquibase = new liquibase.Liquibase("db/changelog/tenants/tenants-changelog-master.xml", new ClassLoaderResourceAccessor(), database);
//            liquibase.update(new Contexts("init"), new LabelExpression());
//            logger.info("✅ Updated schema: {}", schemaName);
//
//        }catch (Exception e)
//        {
//            logger.error(e.getMessage());
//        }
//
//    }
//}
//
