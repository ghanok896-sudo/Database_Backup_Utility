package com.backup.utility.database.sqlite;

import com.backup.utility.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteConnection implements DatabaseConnection {

    private final String url;

    private Connection connection;

    public SQLiteConnection(String url) {
        this.url = url;
    }

    @Override
    public boolean testConnection() {
        try (Connection testConnection =
                     DriverManager.getConnection(url)) {

            return testConnection.isValid(5);

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void connect() {
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to connect to SQLite: " + e.getMessage(),
                    e
            );
        }
    }

    @Override
    public void disconnect() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(
                        "Failed to disconnect from SQLite: "
                                + e.getMessage(),
                        e
                );
            }
        }
    }

    @Override
    public boolean isConnected() {
        try {
            return connection != null
                    && !connection.isClosed()
                    && connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }

    public Connection getConnection() {
        return connection;
    }
}