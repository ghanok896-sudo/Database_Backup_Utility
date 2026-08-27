package com.backup.utility.database.mongodb;

import com.backup.utility.database.DatabaseConnection;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoDBConnection implements DatabaseConnection {

    private final String connectionString;

    private MongoClient mongoClient;

    public MongoDBConnection(String connectionString) {
        this.connectionString = connectionString;
    }

    @Override
    public boolean testConnection() {
        try (MongoClient testClient = MongoClients.create(connectionString)) {

            testClient.listDatabaseNames().first();

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void connect() {
        try {
            mongoClient = MongoClients.create(connectionString);

            mongoClient.listDatabaseNames().first();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to connect to MongoDB: " + e.getMessage(),
                    e
            );
        }
    }

    @Override
    public void disconnect() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
        }
    }

    @Override
    public boolean isConnected() {
        if (mongoClient == null) {
            return false;
        }

        try {
            mongoClient.listDatabaseNames().first();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public MongoClient getMongoClient() {
        return mongoClient;
    }
}