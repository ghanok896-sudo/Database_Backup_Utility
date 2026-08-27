package com.backup.utility.database;

import com.backup.utility.config.DatabaseConfig;
import com.backup.utility.database.mongodb.MongoDBConnection;
import com.backup.utility.database.mysql.MySQLConnection;
import com.backup.utility.database.postgresql.PostgreSQLConnection;
import com.backup.utility.database.sqlite.SQLiteConnection;

public final class DatabaseConnectionFactory {

    private DatabaseConnectionFactory() {
        // Utility class
    }

    public static DatabaseConnection create(DatabaseConfig config) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "Database configuration cannot be null"
            );
        }

        if (config.getDatabaseType() == null
                || config.getDatabaseType().isBlank()) {
            throw new IllegalArgumentException(
                    "Database type is required"
            );
        }

        String databaseType =
                config.getDatabaseType().trim().toUpperCase();

        return switch (databaseType) {

            case "MYSQL" -> new MySQLConnection(
                    buildJdbcUrl(
                            "mysql",
                            config.getHost(),
                            config.getPort(),
                            config.getDatabaseName()
                    ),
                    config.getUsername(),
                    config.getPassword()
            );

            case "POSTGRESQL", "POSTGRES" -> new PostgreSQLConnection(
                    buildJdbcUrl(
                            "postgresql",
                            config.getHost(),
                            config.getPort(),
                            config.getDatabaseName()
                    ),
                    config.getUsername(),
                    config.getPassword()
            );

            case "MONGODB", "MONGO" -> new MongoDBConnection(
                    getMongoConnectionString(config)
            );

            case "SQLITE" -> new SQLiteConnection(
                    getSqliteConnectionString(config)
            );

            default -> throw new IllegalArgumentException(
                    "Unsupported database type: " + databaseType
            );
        };
    }

    private static String buildJdbcUrl(
            String databaseType,
            String host,
            int port,
            String databaseName) {

        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException(
                    "Database host is required"
            );
        }

        if (port <= 0) {
            throw new IllegalArgumentException(
                    "Database port must be greater than zero"
            );
        }

        if (databaseName == null || databaseName.isBlank()) {
            throw new IllegalArgumentException(
                    "Database name is required"
            );
        }

        return "jdbc:" + databaseType
                + "://" + host
                + ":" + port
                + "/" + databaseName;
    }

    private static String getMongoConnectionString(
            DatabaseConfig config) {

        if (config.getConnectionString() != null
                && !config.getConnectionString().isBlank()) {

            return config.getConnectionString();
        }

        String host = config.getHost();

        if (host == null || host.isBlank()) {
            host = "localhost";
        }

        int port = config.getPort();

        if (port <= 0) {
            port = 27017;
        }

        String databaseName = config.getDatabaseName();

        if (databaseName == null || databaseName.isBlank()) {
            return "mongodb://" + host + ":" + port;
        }

        return "mongodb://"
                + host
                + ":"
                + port
                + "/"
                + databaseName;
    }

    private static String getSqliteConnectionString(
            DatabaseConfig config) {

        if (config.getConnectionString() != null
                && !config.getConnectionString().isBlank()) {

            return config.getConnectionString();
        }

        if (config.getDatabaseName() == null
                || config.getDatabaseName().isBlank()) {

            throw new IllegalArgumentException(
                    "SQLite database file is required"
            );
        }

        return "jdbc:sqlite:" + config.getDatabaseName();
    }
}