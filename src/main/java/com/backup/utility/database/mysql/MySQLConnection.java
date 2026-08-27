package com.backup.utility.database.mysql;

import com.backup.utility.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnection implements DatabaseConnection {

    private final String url;
    private final String username;
    private final String password;

    private Connection connection;

    public MySQLConnection(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public boolean testConnection() {
        try (Connection testConnection =
                     DriverManager.getConnection(url, username, password)) {

            return testConnection.isValid(5);

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void connect() {
        try {
            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to connect to MySQL: " + e.getMessage(), e);
        }
    }

    @Override
    public void disconnect() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(
                        "Failed to disconnect from MySQL: " + e.getMessage(), e);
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