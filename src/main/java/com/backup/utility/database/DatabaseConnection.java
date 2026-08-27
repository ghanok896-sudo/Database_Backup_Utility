package com.backup.utility.database;

public interface DatabaseConnection {

    boolean testConnection();

    void connect();

    void disconnect();

    boolean isConnected();
}